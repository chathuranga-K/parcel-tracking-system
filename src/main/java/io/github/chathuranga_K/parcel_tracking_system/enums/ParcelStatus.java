package io.github.chathuranga_K.parcel_tracking_system.enums;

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
    RETURNED_TO_SENDER,         // Parcel has been returned to the sender
}
