package mediaRentalManager;

enum Plan {
    LIMITED,
    UNLIMITED;

    static Plan fromString(String s) {
        if (s == null) return LIMITED;
        String t = s.trim().toUpperCase();
        if ("UNLIMITED".equals(t)) return UNLIMITED;
        return LIMITED;
    }
}
