
package programs;

public class Passport implements Comparable<Passport> {
    
    private String firstName;
    private String middleName;
    private String lastName;
    private char   separatorChar;
    private StringBuffer visaStamps = new StringBuffer(); 

   
    private static int passportObjectCount = 0;

    
    public Passport(String firstname, String middlename, String lastname) {
        this.firstName      = validateAndFormat(firstname);
        this.middleName     = validateAndFormat(middlename);
        this.lastName       = validateAndFormat(lastname);
        this.separatorChar  = ',';                 
        this.visaStamps     = new StringBuffer();
        passportObjectCount++;
    }

    
    public Passport(String firstname, String lastname) {
        this.firstName      = validateAndFormat(firstname);
        this.middleName     = "";                  
        this.lastName       = validateAndFormat(lastname);
        this.separatorChar  = ',';
        this.visaStamps     = new StringBuffer();
        passportObjectCount++;
    }

   
    public Passport() {
        this.firstName      = "Samplefirstname";
        this.middleName     = "Samplemiddlename";
        this.lastName       = "Samplelastname";
        this.separatorChar  = ',';
        this.visaStamps     = new StringBuffer();
        passportObjectCount++;
    }

    
    public Passport(Passport passport) {
        if (passport == null) {
            this.firstName      = "Samplefirstname";
            this.middleName     = "Samplemiddlename";
            this.lastName       = "Samplelastname";
            this.separatorChar  = ',';
            this.visaStamps     = new StringBuffer();
        } else {
            this.firstName      = passport.firstName;
            this.middleName     = passport.middleName;
            this.lastName       = passport.lastName;
            this.separatorChar  = passport.separatorChar;
            this.visaStamps     = new StringBuffer();
            this.visaStamps.append(passport.visaStamps.toString()); 
        }
        passportObjectCount++;
    }

    

    @Override
    public String toString() {
       
        StringBuilder out = new StringBuilder();
        out.append(lastName == null ? "" : lastName);
        out.append(separatorChar);
        out.append(firstName == null ? "" : firstName);
        if (middleName != null && !middleName.isBlank()) {
            out.append(separatorChar);
            out.append(middleName);
        }
        return out.toString();
    }

    public Passport addStamp(String stamp) {
        if (stamp != null) {
            visaStamps.append(stamp); 
        }
        return this; 
    }

   
    public StringBuffer getStamps() {
        return new StringBuffer(visaStamps.toString());
    }

    public char getSeparator() {
        return separatorChar;
    }

    public boolean setSeparator(char separator) {
        this.separatorChar = separator; 
        return true;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Passport)) return false;
        Passport other = (Passport) obj;

        return sameIgnoreCase(this.firstName, other.firstName)
            && sameIgnoreCase(this.middleName, other.middleName)
            && sameIgnoreCase(this.lastName, other.lastName);
        
    }

    @Override
    public int compareTo(Passport passport) {
        if (passport == null) return 1; 
        int c;

        c = compareIgnoreCase(this.lastName, passport.lastName);
        if (c != 0) return c;

        c = compareIgnoreCase(this.firstName, passport.firstName);
        if (c != 0) return c;

        return compareIgnoreCase(this.middleName, passport.middleName);
    }

    public static int getNumberOfPassportObjects() {
        return passportObjectCount;
    }

    public static void resetNumberOfPassportObjects() {
        passportObjectCount = 0;
    }

   
    public static Passport normalize(Passport passport, boolean uppercase) {
        if (passport == null) return null;

        String f = changeCase(passport.firstName, uppercase);
        String m = changeCase(passport.middleName, uppercase);
        String l = changeCase(passport.lastName, uppercase);

        Passport normalized = new Passport();  
        normalized.firstName     = f;
        normalized.middleName    = m;
        normalized.lastName      = l;
        normalized.separatorChar = passport.separatorChar;
        normalized.visaStamps    = new StringBuffer(); 
        return normalized;
    }

    public boolean changeLastname(String lastname) {
        String formatted = validateAndFormat(lastname);
        if (formatted == null) return false;
        this.lastName = formatted;
        return true;
    }

    
    private static String validateAndFormat(String name) {
        if (name == null || name.isBlank()) return null;
        String trimmedLower = name.trim().toLowerCase();
        char first = Character.toUpperCase(trimmedLower.charAt(0));
        if (trimmedLower.length() == 1) return String.valueOf(first);
        return first + trimmedLower.substring(1);
    }

    private static boolean sameIgnoreCase(String a, String b) {
        if (a == b) return true;
        if (a == null || b == null) return false;
        return a.equalsIgnoreCase(b);
    }

    private static int compareIgnoreCase(String a, String b) {
        if (a == b) return 0;
        if (a == null) return -1;
        if (b == null) return 1;
        return a.toLowerCase().compareTo(b.toLowerCase());
    }

    private static String changeCase(String s, boolean toUpper) {
        if (s == null) return null;
        return toUpper ? s.toUpperCase() : s.toLowerCase();
    }
}