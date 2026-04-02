package mediaRentalManager;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;


public class MediaRentalManager implements MediaRentalManagerInt {

    private final ArrayList<Customer> customers = new ArrayList<>();
    private final ArrayList<Media> media = new ArrayList<>();

    private int limitedPlanLimit = 2;

    
    public void setLimitedPlanLimit(int value) {
        if (value < 0) value = 0;
        this.limitedPlanLimit = value;
    }

    
    public void addCustomer(String name, String address, String plan) {
        if (name == null || address == null || plan == null) return;
        if (findCustomer(name) != null) return; 
        Plan parsed = Plan.fromString(plan);
        customers.add(new Customer(name, address, parsed));
        customers.sort(Comparator.comparing(Customer::getName));
    }

    public void addMovie(String title, int copiesAvailable, String rating) {
        if (title == null || rating == null) return;
        if (findMedia(title) != null) return; 
        media.add(new Movie(title, copiesAvailable, rating));
        media.sort(Comparator.comparing(Media::getTitle));
    }

    public void addAlbum(String title, int copiesAvailable, String artist, String songs) {
        if (title == null || artist == null || songs == null) return;
        if (findMedia(title) != null) return;
        media.add(new Album(title, copiesAvailable, artist, songs));
        media.sort(Comparator.comparing(Media::getTitle));
    }

    
    public boolean addToQueue(String customerName, String mediaTitle) {
        Customer c = findCustomer(customerName);
        Media m = findMedia(mediaTitle);
        if (c == null || m == null) return false;

       
        if (c.getQueue().contains(mediaTitle)) return false;
        if (c.getRented().contains(mediaTitle)) return false;

        c.getQueue().add(mediaTitle);
        return true;
    }

    public boolean removeFromQueue(String customerName, String mediaTitle) {
        Customer c = findCustomer(customerName);
        if (c == null) return false;
        return c.getQueue().remove(mediaTitle);
    }

    
    public String processRequests() {
        StringBuilder sb = new StringBuilder();
        ArrayList<Customer> ordered = new ArrayList<>(customers);
        ordered.sort(Comparator.comparing(Customer::getName));

        for (Customer c : ordered) {
            int capacity = rentalCapacityFor(c);

            ArrayList<String> queueSnapshot = new ArrayList<>(c.getQueue());
            for (String title : queueSnapshot) {
                if (capacity <= 0) break;

                Media m = findMedia(title);
                if (m == null) {
                    c.getQueue().remove(title);
                    continue;
                }

                if (m.getCopiesAvailable() > 0 && !c.getRented().contains(title)) {
                    m.decCopy();
                    c.getQueue().remove(title);
                    if (!c.getRented().contains(title)) c.getRented().add(title);
                    sb.append("Sending ").append(title).append(" to ").append(c.getName()).append("\n");
                    capacity--;
                }
            }
        }
        return sb.toString().trim();
    }

    private int rentalCapacityFor(Customer c) {
        if (c.getPlan() == Plan.UNLIMITED) return Integer.MAX_VALUE;
        int already = c.getRented().size();
        int remaining = limitedPlanLimit - already;
        return Math.max(0, remaining);
    }

    
    public boolean returnMedia(String customerName, String mediaTitle) {
        Customer c = findCustomer(customerName);
        Media m = findMedia(mediaTitle);
        if (c == null || m == null) return false;

        boolean removed = c.getRented().remove(mediaTitle);
        if (removed) {
            m.incCopy();
            return true;
        }
        return false;
    }

   
    public ArrayList<String> searchMedia(String title, String rating, String artist, String songs) {
        String t  = normalizeEmptyToNull(title);
        String r  = normalizeEmptyToNull(rating);
        String ar = normalizeEmptyToNull(artist);
        String so = normalizeEmptyToNull(songs);

        ArrayList<String> matches = new ArrayList<>();

        for (Media m : media) {
            
            if (t != null && !m.getTitle().equals(t)) continue;

            if (m instanceof Movie) {
                Movie mv = (Movie) m;

               
                if (ar != null || so != null) continue;

               
                if (r != null) {
                    if (mv.getRating() == null || !mv.getRating().equals(r)) continue;
                }

                matches.add(m.getTitle());

            } else { 
                Album al = (Album) m;

               
                if (r != null) continue;

                
                if (ar != null) {
                    if (al.getArtist() == null || !al.getArtist().equals(ar)) continue;
                }

                
                if (so != null) {
                    String albumSongs = al.getSongs();
                    if (albumSongs == null || albumSongs.indexOf(so) == -1) continue;
                }

                matches.add(m.getTitle());
            }
        }

        Collections.sort(matches);
        return matches;
    }

    private static String normalizeEmptyToNull(String s) {
        if (s == null) return null;
        String t = s.trim();
        return t.isEmpty() ? null : t;
    }

    
    public String getAllCustomersInfo() {
        StringBuilder sb = new StringBuilder();
        sb.append("***** Customers' Information *****\n");

        ArrayList<Customer> ordered = new ArrayList<>(customers);
        ordered.sort(Comparator.comparing(Customer::getName));

        for (int i = 0; i < ordered.size(); i++) {
            Customer c = ordered.get(i);
            sb.append("Name: ").append(c.getName())
              .append(", Address: ").append(c.getAddress())
              .append(", Plan: ").append(c.getPlan().name()).append("\n");

            sb.append("Rented: ").append(listToString(c.getRented())).append("\n");
            sb.append("Queue: ").append(listToString(c.getQueue()));

            if (i != ordered.size() - 1) sb.append("\n");
        }
        return sb.toString();
    }

    public String getAllMediaInfo() {
        StringBuilder sb = new StringBuilder();
        sb.append("***** Media Information *****\n");

        ArrayList<Media> ordered = new ArrayList<>(media);
        ordered.sort(Comparator.comparing(Media::getTitle));

        for (int i = 0; i < ordered.size(); i++) {
            Media m = ordered.get(i);
            if (m instanceof Movie) {
                Movie mv = (Movie) m;
                sb.append("Title: ").append(mv.getTitle())
                  .append(", Copies Available: ").append(mv.getCopiesAvailable())
                  .append(", Rating: ").append(mv.getRating());
            } else {
                Album al = (Album) m;
                sb.append("Title: ").append(al.getTitle())
                  .append(", Copies Available: ").append(al.getCopiesAvailable())
                  .append(", Artist: ").append(al.getArtist())
                  .append(", Songs: ").append(al.getSongs());
            }
            if (i != ordered.size() - 1) sb.append("\n");
        }
        return sb.toString();
    }

    private String listToString(ArrayList<String> list) {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i));
            if (i != list.size() - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    private Customer findCustomer(String name) {
        if (name == null) return null;
        for (Customer c : customers) {
            if (name.equals(c.getName())) return c;
        }
        return null;
    }

    private Media findMedia(String title) {
        if (title == null) return null;
        for (Media m : media) {
            if (title.equals(m.getTitle())) return m;
        }
        return null;
    }
}
