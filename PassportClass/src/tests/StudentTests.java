package tests;

import static org.junit.Assert.*; 
import org.junit.Test;
import org.junit.FixMethodOrder;
import org.junit.runners.MethodSorters;

import programs.Passport;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class StudentTests {

    
    @Test
    public void test01_threeArgConstructor_ToString_DefaultSep() {
        Passport.resetNumberOfPassportObjects();
        Passport p = new Passport("claudia", "I.", "smith");
        System.out.println("EXPECTED:  Smith,Claudia,I.");
        System.out.println("ACTUAL:    " + p.toString());
        System.out.println("Separator: " + p.getSeparator());
    }

   
    @Test
    public void test02_twoArgConstructor_OmitsMiddle() {
        Passport.resetNumberOfPassportObjects();
        Passport p = new Passport("John", "RoberTs");
        System.out.println("EXPECTED:  Roberts,John");
        System.out.println("ACTUAL:    " + p.toString());
    }

    
    @Test
    public void test03_defaultConstructor_ToString() {
        Passport.resetNumberOfPassportObjects();
        Passport p = new Passport();
        System.out.println("EXPECTED:  Samplelastname,Samplefirstname,Samplemiddlename");
        System.out.println("ACTUAL:    " + p.toString());
    }

    
    @Test
    public void test04_addStamp_Chain_GetStamps() {
        Passport.resetNumberOfPassportObjects();
        Passport p = new Passport("traveling", "tom"); 
        p.addStamp("Spain").addStamp("London").addStamp("France");
        System.out.println("EXPECTED NAME:   Tom,Traveling");
        System.out.println("ACTUAL NAME:     " + p.toString());
        System.out.println("EXPECTED STAMPS: SpainLondonFrance");
        System.out.println("ACTUAL STAMPS:   " + p.getStamps());
    }

    
    @Test
    public void test05_setSeparator_ReflectedInToString() {
        Passport.resetNumberOfPassportObjects();
        Passport p = new Passport("claudia", "I.", "smith");
        System.out.println("Before sep: " + p.toString());
        p.setSeparator('#');
        System.out.println("EXPECTED:  Smith#Claudia#I.");
        System.out.println("ACTUAL:    " + p.toString());
        System.out.println("Separator now: " + p.getSeparator());
    }

    
    @Test
    public void test06_equals_IgnoresCase_Stamps_Sep() {
        Passport.resetNumberOfPassportObjects();
        Passport a = new Passport("claudia", "I.", "smith");
        Passport b = new Passport("CLAUDIA", "I.", "SMITH");
        a.addStamp("Spain");
        a.setSeparator('#');
        System.out.println("a.equals(b) EXPECTED: true");
        System.out.println("a.equals(b) ACTUAL:   " + a.equals(b));
        System.out.println("b.equals(a) ACTUAL:   " + b.equals(a));
    }

    
    @Test
    public void test07_compareTo_Ordering() {
        Passport.resetNumberOfPassportObjects();
        Passport a = new Passport("claudia", "I.", "smith");  
        Passport b = new Passport("John", "RoberTs");         
        Passport c = new Passport("CLAUDIA", "I.", "smith");  

        System.out.println("a vs b (Smith > Roberts) EXPECTED: positive");
        System.out.println("ACTUAL: " + a.compareTo(b));
        System.out.println("b vs a EXPECTED: negative");
        System.out.println("ACTUAL: " + b.compareTo(a));
        System.out.println("a vs c (same names) EXPECTED: 0");
        System.out.println("ACTUAL: " + a.compareTo(c));
    }

    
    @Test
    public void test08_normalize_ToUppercase_PreservesStampsAndSeparator() {
        Passport.resetNumberOfPassportObjects();
        Passport p = new Passport("traveling", "tom");
        p.addStamp("Spain").addStamp("London").addStamp("France");
        p.setSeparator('#');

        Passport upper = Passport.normalize(p, true);
        System.out.println("EXPECTED NAME:   TOM#TRAVELING");
        System.out.println("ACTUAL NAME:     " + upper.toString());
        System.out.println("EXPECTED STAMPS: SpainLondonFrance");
        System.out.println("ACTUAL STAMPS:   " + upper.getStamps());
        System.out.println("EXPECTED SEP:    #");
        System.out.println("ACTUAL SEP:      " + upper.getSeparator());
    }

   
    @Test
    public void test09_normalize_ToLowercase_PreservesStampsAndSeparator() {
        Passport.resetNumberOfPassportObjects();
        Passport p = new Passport("TRAVELING", "TOM");
        p.addStamp("S1");
        p.setSeparator(',');

        Passport lower = Passport.normalize(p, false);
        System.out.println("EXPECTED NAME:   tom,traveling");
        System.out.println("ACTUAL NAME:     " + lower.toString());
        System.out.println("EXPECTED STAMPS: S1");
        System.out.println("ACTUAL STAMPS:   " + lower.getStamps());
        System.out.println("EXPECTED SEP:    ,");
        System.out.println("ACTUAL SEP:      " + lower.getSeparator());
    }

   
    @Test
    public void test10_copyConstructor_DeepCopiesStamps() {
        Passport.resetNumberOfPassportObjects();
        Passport original = new Passport("a", "b", "c");
        original.addStamp("S1").addStamp("S2");
        original.setSeparator('|');

        Passport copy = new Passport(original);
        copy.addStamp("S3"); 
        System.out.println("Original stamps EXPECTED: S1S2");
        System.out.println("Original stamps ACTUAL:   " + original.getStamps());
        System.out.println("Copy stamps EXPECTED:     S1S2S3");
        System.out.println("Copy stamps ACTUAL:       " + copy.getStamps());
        System.out.println("Copy toString (same sep): " + copy.toString()); 
    }


    @Test
    public void test11_changeLastname_ValidThenInvalid() {
        Passport.resetNumberOfPassportObjects();
        Passport p = new Passport("a", "b"); 
        System.out.println("Before:  " + p.toString());
        boolean ok1 = p.changeLastname("  SMITH  ");
        System.out.println("Change to 'SMITH' ok? EXPECTED: true, ACTUAL: " + ok1);
        System.out.println("After:   " + p.toString());
        boolean ok2 = p.changeLastname("   "); 
        System.out.println("Change to blank ok?   EXPECTED: false, ACTUAL: " + ok2);
        System.out.println("After:   " + p.toString());
    }

    
    @Test
    public void test12_objectCount_GetAndReset() {
        Passport.resetNumberOfPassportObjects();
        Passport p1 = new Passport("x", "y", "z"); 
        Passport p2 = new Passport("m", "n");      
        Passport p3 = new Passport();              
        Passport p4 = new Passport(p1);            
        Passport n1 = Passport.normalize(p1, true);
        System.out.println("EXPECTED COUNT: 5");
        System.out.println("ACTUAL COUNT:   " + Passport.getNumberOfPassportObjects());

        Passport.resetNumberOfPassportObjects();
        System.out.println("After reset EXPECTED: 0");
        System.out.println("After reset ACTUAL:   " + Passport.getNumberOfPassportObjects());

        
        assertNotNull(p1); assertNotNull(p2); assertNotNull(p3); assertNotNull(p4); assertNotNull(n1);
    }
}
