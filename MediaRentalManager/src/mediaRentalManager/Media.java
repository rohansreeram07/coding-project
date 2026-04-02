package mediaRentalManager;

abstract class Media {
    private final String title;
    private int copiesAvailable;

    protected Media(String title, int copiesAvailable) {
        this.title = title;
        this.copiesAvailable = Math.max(0, copiesAvailable);
    }

    public String getTitle() {
        return title;
    }

    public int getCopiesAvailable() {
        return copiesAvailable;
    }

    public void incCopy() {
        copiesAvailable++;
    }

    public void decCopy() {
        if (copiesAvailable > 0) copiesAvailable--;
    }
}
