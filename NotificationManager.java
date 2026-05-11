import java.util.ArrayList;

public class NotificationManager {

    private ArrayList<Offer> offers;

    // Constructor
    public NotificationManager() {

        offers = new ArrayList<>();
    }

    // Add Offer
    public void addOffer(Offer offer) {

        offers.add(offer);
    }

    // Get Offers
    public ArrayList<Offer> getOffers() {

        return offers;
    }
}