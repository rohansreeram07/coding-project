package tests;

import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.FixMethodOrder;
import org.junit.runners.MethodSorters;

import photomanager.*;
import java.io.*;


@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class StudentTests {

 
    @Test
    public void student01_constructorValid() {
        Photo sample = new Photo("img1.jpg", 200, 100, "09/17/2020-10:00");
        assertEquals("img1.jpg,200,100,09/17/2020-10:00", sample.toString());
    }

    @Test(expected = IllegalArgumentException.class)
    public void student02_constructorInvalidWidth() {
        new Photo("img2.jpg", 0, 100, "09/17/2020-10:00");
    }

    @Test(expected = IllegalArgumentException.class)
    public void student03_constructorInvalidSource() {
        new Photo("", 50, 50, "09/17/2020-10:00");
    }

    @Test
    public void student04_addCommentsValid() {
        Photo sample = new Photo("pic.jpg", 100, 100, "09/17/2020-10:00");
        sample.addComments("Nice").addComments("Cool");
        assertEquals("Nice,Cool", sample.getComments());
    }

    @Test(expected = IllegalArgumentException.class)
    public void student05_addCommentsInvalid() {
        Photo sample = new Photo("bad.jpg", 50, 50, "09/17/2020-10:00");
        sample.addComments(" ");
    }

    @Test
    public void student06_copyConstructorDeepCopy() {
        Photo original = new Photo("cat.jpg", 200, 200, "09/17/2020-10:00");
        original.addComments("Cute");
        Photo copy = new Photo(original);
        copy.addComments("Adorable");

        
        assertNotSame(original.getComments(), copy.getComments());
        assertEquals("Cute", original.getComments());
        assertEquals("Cute,Adorable", copy.getComments());
    }

    @Test
    public void student07_compareToOrder() {
        Photo early = new Photo("day1.jpg", 100, 100, "09/10/2020-10:00");
        Photo later = new Photo("day2.jpg", 100, 100, "09/11/2020-10:00");
        assertTrue(early.compareTo(later) < 0);
    }

    @Test
    public void student08_addPhotoValid() {
        PhotoManager manager = new PhotoManager();
        boolean added = manager.addPhoto("a.jpg", 100, 100, "09/17/2020-10:00");
        assertTrue(added);
        assertEquals(0, manager.findPhoto("a.jpg"));
    }

    @Test
    public void student09_addPhotoInvalid() {
        PhotoManager manager = new PhotoManager();
        boolean added = manager.addPhoto("", 100, 100, "09/17/2020-10:00");
        assertFalse(added);
    }

    @Test
    public void student10_findPhotoNotFound() {
        PhotoManager manager = new PhotoManager();
        manager.addPhoto("a.jpg", 100, 100, "09/17/2020-10:00");
        assertEquals(-1, manager.findPhoto("b.jpg"));
    }

    @Test
    public void student11_addCommentAndGetComments() {
        PhotoManager manager = new PhotoManager();
        manager.addPhoto("dog.jpg", 100, 100, "09/17/2020-10:00");
        assertTrue(manager.addComment("dog.jpg", "Fluffy"));
        assertEquals("Fluffy", manager.getComments("dog.jpg"));
    }

    @Test
    public void student12_removePhoto() {
        PhotoManager manager = new PhotoManager();
        manager.addPhoto("x.jpg", 100, 100, "09/17/2020-10:00");
        assertTrue(manager.removePhoto("x.jpg"));
        assertFalse(manager.removePhoto("x.jpg"));
    }

    @Test
    public void student13_removeAllPhotos() {
        PhotoManager manager = new PhotoManager();
        manager.addPhoto("p1.jpg", 100, 100, "09/17/2020-10:00");
        manager.addPhoto("p2.jpg", 100, 100, "09/18/2020-10:00");
        manager.removeAllPhotos();
        assertEquals(-1, manager.findPhoto("p1.jpg"));
        assertEquals(-1, manager.findPhoto("p2.jpg"));
    }

    @Test
    public void student14_sortPhotosByDate() {
        PhotoManager manager = new PhotoManager();
        manager.addPhoto("b.jpg", 100, 100, "09/20/2020-10:00");
        manager.addPhoto("a.jpg", 100, 100, "09/10/2020-10:00");
        manager.sortPhotosByDate();
        assertTrue(manager.toString().startsWith("a.jpg"));
    }

    @Test
    public void student15_loadPhotosValidFile() throws Exception {
      
        PrintWriter writer = new PrintWriter("test_photos.txt");
        writer.println("p1.jpg 100 100 09/17/2020-10:00");
        writer.println("p2.jpg 200 200 09/18/2020-10:00");
        writer.close();

        PhotoManager manager = new PhotoManager();
        assertTrue(manager.loadPhotos("test_photos.txt"));
        assertEquals(2, manager.toString().split("\n").length);


        new File("test_photos.txt").delete();
    }

    @Test
    public void student16_loadPhotosFileNotFound() {
        PhotoManager manager = new PhotoManager();
        assertFalse(manager.loadPhotos("does_not_exist.txt"));
    }
}
