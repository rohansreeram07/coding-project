package photomanager;

import java.io.*;
import java.util.*;


public class PhotoManager {
    private ArrayList<Photo> allPhotos;

    
    public PhotoManager() {
        allPhotos = new ArrayList<Photo>();
    }

   
    public boolean addPhoto(String photoSource, int width, int height, String date) {
       
        if (photoSource == null || date == null) {
            System.err.println("addPhoto: Invalid arguments");
            return false;
        }

        
        if (findPhoto(photoSource) != -1) {
            return false;
        }

        try {
            Photo newPhoto = new Photo(photoSource, width, height, date);
            allPhotos.add(newPhoto);
            return true;
        } catch (IllegalArgumentException e) {
            System.err.println("addPhoto: Invalid arguments");
            return false;
        }
    }

   
    public String toString() {
        StringBuilder output = new StringBuilder();
        for (int i = 0; i < allPhotos.size(); i++) {
            output.append(allPhotos.get(i).toString());
            if (i < allPhotos.size() - 1) {
                output.append("\n");
            }
        }
        return output.toString();
    }

   
    public int findPhoto(String photoSource) {
        if (photoSource == null) {
            return -1;
        }

        for (int i = 0; i < allPhotos.size(); i++) {
            Photo current = allPhotos.get(i);
            if (current.getPhotoSource().equals(photoSource)) {
                return i;
            }
        }
        return -1;
    }

    
    public boolean addComment(String photoSource, String newComment) {
        if (photoSource == null || newComment == null || newComment.isBlank()) {
            return false;
        }

        int index = findPhoto(photoSource);
        if (index == -1) {
            return false;
        }

        try {
            allPhotos.get(index).addComments(newComment);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    
    public String getComments(String photoSource) {
        int index = findPhoto(photoSource);
        if (photoSource == null || index == -1) {
            return null;
        }
        return allPhotos.get(index).getComments();
    }

    
    public void removeAllPhotos() {
        allPhotos.clear();
    }

   
    public boolean removePhoto(String photoSource) {
        int index = findPhoto(photoSource);
        if (photoSource == null || index == -1) {
            return false;
        }
        allPhotos.remove(index);
        return true;
    }

   
    public boolean loadPhotos(String filename) {
        if (filename == null) {
            return false;
        }

        try {
            Scanner inputFile = new Scanner(new File(filename));

            while (inputFile.hasNext()) {
                String source = inputFile.next();
                int width = inputFile.nextInt();
                int height = inputFile.nextInt();
                String date = inputFile.next();

                try {
                    Photo photo = new Photo(source, width, height, date);
                    allPhotos.add(photo);
                } catch (IllegalArgumentException e) {
                   
                }
            }
            inputFile.close();
            return true;
        } catch (FileNotFoundException e) {
            System.err.println("Error loading file: " + filename);
            return false;
        }
    }

   
    public void sortPhotosByDate() {
        Collections.sort(allPhotos);
    }

   
    public void createHTMLPage(String htmlFilename) {
        String body = "";
        for (Photo photo : allPhotos) {
            body += "<img src=\"" + photo.getPhotoSource() + "\" ";
            body += "width=\"" + photo.getWidth() + "\" ";
            body += "height=\"" + photo.getHeight() + "\" ";
            body += "alt=\"photo image\"><br>\n";
        }
        Utilities.generateHTMLPageWithBody(htmlFilename, body);
    }
}
