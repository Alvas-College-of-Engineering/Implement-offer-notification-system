import java.time.LocalDate;
public class Offer {

    private String description;
    private LocalDate validityDate;

    // Constructor
    public Offer(String description,
                 LocalDate validityDate) {

        this.description = description;
        this.validityDate = validityDate;
    }

    // Check active status
    public boolean isActive() {

        return validityDate.isAfter(LocalDate.now())
                || validityDate.isEqual(LocalDate.now());
    }

    @Override
    public String toString() {

        return "Offer : " + description
                + "\nValidity : " + validityDate
                + "\nStatus : "
                + (isActive() ? "Active" : "Expired");
    }
}