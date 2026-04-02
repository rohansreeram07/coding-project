package mediaRentalManager;

class Movie extends Media {
    private final String rating;

    Movie(String title, int copiesAvailable, String rating) {
        super(title, copiesAvailable);
        this.rating = rating;
    }

    public String getRating() {
        return rating;
    }
}
