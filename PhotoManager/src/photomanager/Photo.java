package photomanager;


public class Photo implements Comparable<Photo> {

    private String photoSource;
    private int width, height;
    private String date;
    private StringBuffer comments;

    
    public Photo(String photoSource, int width, int height, String date) {
        if (photoSource == null || date == null ||
            photoSource.isBlank() || date.isBlank() ||
            width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Constructor: Invalid arguments");
        }

        this.photoSource = photoSource;
        this.width = width;
        this.height = height;
        this.date = date;
        comments = new StringBuffer();
    }

   
    public String toString() {
        return photoSource + "," + width + "," + height + "," + date;
    }

    
    public String getPhotoSource() {
        return photoSource;
    }

    
    public int getWidth() {
        return width;
    }

   
    public int getHeight() {
        return height;
    }

   
    public String getDate() {
        return date;
    }

  
    public Photo addComments(String newComment) {
        if (newComment == null || newComment.isBlank()) {
            throw new IllegalArgumentException("Invalid comment");
        }

        if (comments.length() > 0) {
            comments.append(",");
        }
        comments.append(newComment);
        return this;
    }

   
    public String getComments() {
        return comments.toString();
    }

   
    public Photo(Photo photo) {
        if (photo == null) {
            throw new IllegalArgumentException("Constructor: Invalid arguments");
        }
        photoSource = photo.photoSource;
        width = photo.width;
        height = photo.height;
        date = photo.date;
        comments = new StringBuffer(photo.comments.toString());
    }

   
    public int compareTo(Photo otherPhoto) {
        long thisDate = Utilities.getDate(date);
        long otherDate = Utilities.getDate(otherPhoto.date);
        return Long.compare(thisDate, otherDate);
    }
}
