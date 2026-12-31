package io.github.chathuranga_K.parcel_tracking_system.model;

import io.github.chathuranga_K.parcel_tracking_system.enums.Category;
import io.github.chathuranga_K.parcel_tracking_system.enums.ParcelStatus;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDateTime;

@Entity
public class Parcel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String trackingId;
    @NotBlank(message = "Sender name is required.")
    private String senderName;
    @NotBlank(message = "Sender address is required.")
    private String senderAddress;
    @NotBlank(message = "Receiver name is required.")
    private String receiverName;
    @NotBlank(message = "Receiver address is required.")
    private String receiverAddress;
    @NotNull(message = "Weight is required.")
    @Positive(message = "Weight must be greater than zero.")
    private Double weight;
    private Category category;
    private ParcelStatus status;
    private LocalDateTime registeredDate;

    @ManyToOne
    private PostOffice originLocation;
    @ManyToOne
    private PostOffice destinationLocation;
    @ManyToOne
    private PostOffice currentLocation;

    // Default constructor for JPA
    public Parcel() {}

    // Parameterized constructor for creating a new Parcel
    public Parcel(String trackingId, String senderName, String senderAddress, String receiverName, String receiverAddress, Double weight, Category category, ParcelStatus status, LocalDateTime registeredDate, PostOffice originLocation, PostOffice destinationLocation, PostOffice currentLocation) {
        this.trackingId = trackingId;
        this.senderName = senderName;
        this.senderAddress = senderAddress;
        this.receiverName = receiverName;
        this.receiverAddress = receiverAddress;
        this.weight = weight;
        this.category = category;
        this.status = status;
        this.registeredDate = registeredDate;
        this.originLocation = originLocation;
        this.destinationLocation = destinationLocation;
        this.currentLocation = currentLocation;
    }

    // Getters and Setters
    // id
    public Long getId() {
        return id;}
    public void setId(Long id) {
        this.id = id;}

    // trackingId
    public String getTrackingId() {
        return trackingId;}
    public void setTrackingId(String trackingId) {
        this.trackingId = trackingId;}

    // senderName
    public String getSenderName() {
        return senderName;}
    public void setSenderName(String senderName) {
        this.senderName = senderName;}

    // senderAddress
    public String getSenderAddress() {
        return senderAddress;}
    public void setSenderAddress(String senderAddress) {
        this.senderAddress = senderAddress;}

    // receiverName
    public String getReceiverName() {
        return receiverName;}
    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;}

    // receiverAddress
    public String getReceiverAddress() {
        return receiverAddress;}
    public void setReceiverAddress(String receiverAddress) {
        this.receiverAddress = receiverAddress;}

    // weight
    public Double getWeight() {
        return weight;}
    public void setWeight(Double weight) {
        this.weight = weight;}

    // category
    public Category getCategory() {
        return category;}
    public void setCategory(Category category) {
        this.category = category;}

    // status
    public ParcelStatus getStatus() {
        return status;}
    public void setStatus(ParcelStatus status) {
        this.status = status;}

    // registeredDate
    public LocalDateTime getRegisteredDate() {
        return registeredDate;}
    public void setRegisteredDate(LocalDateTime registeredDate) {
        this.registeredDate = registeredDate;}

    // originLocation
    public PostOffice getOriginLocation() {
        return originLocation;}
    public void setOriginLocation(PostOffice originLocation) {
        this.originLocation = originLocation;}

    // destinationLocation
    public PostOffice getDestinationLocation() {
        return destinationLocation;}
    public void setDestinationLocation(PostOffice destinationLocation) {
        this.destinationLocation = destinationLocation;}

    // currentLocation
    public PostOffice getCurrentLocation() {
        return currentLocation;}
    public void setCurrentLocation(PostOffice currentLocation) {
        this.currentLocation = currentLocation;}
}