package io.github.chathuranga_K.parcel_tracking_system.enums;

import java.util.List;

// Status of a parcel in the tracking system
public enum ParcelStatus {
    REGISTERED,                 // Parcel has been registered in the system
    ACCEPTED_AT_POST_OFFICE,    // Parcel has been accepted at the post office
    IN_TRANSIT,                 // Parcel is currently in transit to the destination
    ARRIVED_AT_DESTINATION,     // Parcel has arrived at the destination
    OUT_FOR_DELIVERY,           // Parcel is out for delivery
    DELIVERED,                  // Parcel has been successfully delivered
    DELIVERY_FAILED,            // Delivery attempt failed
    ON_HOLD,                    // Parcel is on hold
    RETURNED_TO_SENDER;

    // Returns the next possible statuses for the current status
    public List<ParcelStatus> getNextStatuses() {
        switch (this) {
            case REGISTERED:
                return List.of(ACCEPTED_AT_POST_OFFICE);
            case ACCEPTED_AT_POST_OFFICE:
                return List.of(IN_TRANSIT);
            case IN_TRANSIT:
                return List.of(ARRIVED_AT_DESTINATION);
            case ARRIVED_AT_DESTINATION:
                return List.of(OUT_FOR_DELIVERY);
            case OUT_FOR_DELIVERY:
                return List.of(DELIVERED, DELIVERY_FAILED);
            case DELIVERY_FAILED:
                return List.of(ON_HOLD, RETURNED_TO_SENDER);
            case ON_HOLD:
                return List.of(OUT_FOR_DELIVERY, RETURNED_TO_SENDER);
            default:
                return List.of();
        }
    }
}
