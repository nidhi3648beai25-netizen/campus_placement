
package placement;

import java.util.ArrayList;

public class OfferService {

    private ArrayList<Offer> offers;
    private ArrayList<JobApplication> applications;

    public OfferService(ArrayList<Offer> offers,
                        ArrayList<JobApplication> applications) {

        this.offers = offers;
        this.applications = applications;
    }

    public void addOffer(Offer offer)
            throws NotFoundException, ValidationException {

        boolean applicationFound = false;

        for (JobApplication a : applications) {

            if (a.getApplicationId() == offer.getApplicationId()) {
                applicationFound = true;
                break;
            }
        }

        if (!applicationFound) {
            throw new NotFoundException("Application not found.");
        }

        if (offer.getOfferId() <= 0) {
            throw new ValidationException("Invalid offer ID.");
        }

        if (offer.getStatus() == null || offer.getStatus().trim().isEmpty()) {
            throw new ValidationException("Offer status cannot be empty.");
        }

        if (offerExists(offer.getOfferId())) {
            throw new ValidationException("Duplicate offer ID.");
        }

        offers.add(offer);

        System.out.println("Offer added successfully!");
    }

    private boolean offerExists(int id) {

        for (Offer o : offers) {

            if (o.getOfferId() == id) {
                return true;
            }
        }

        return false;
    }

    public void displayOffers() {

        if (offers.isEmpty()) {
            System.out.println("No offers available.");
            return;
        }

        for (Offer o : offers) {
            o.displayDetails();
        }
    }
}
