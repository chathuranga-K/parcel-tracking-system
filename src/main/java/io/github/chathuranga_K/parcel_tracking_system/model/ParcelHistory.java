package io.github.chathuranga_K.parcel_tracking_system.model;

import io.github.chathuranga_K.parcel_tracking_system.enums.ParcelStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
public class ParcelHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private Parcel parcel;
    private ParcelStatus status;
    @ManyToOne
    private PostOffice location;
    private LocalDateTime statusDate;
    private String remarks;

    // Default constructor
    public ParcelHistory() {}

    // Parameterized constructor
    public ParcelHistory(Parcel parcel, ParcelStatus status, PostOffice location, LocalDateTime statusDate, String remarks) {
        this.parcel = parcel;
        this.status = status;
        this.location = location;
        this.statusDate = statusDate;
        this.remarks = remarks;
    }

    // Getters and Setters
    // id
    public Long getId() {
        return id;}
    public void setId(Long id) {
        this.id = id;}

    // parcel
    public Parcel getParcel() {
        return parcel;}
    public void setParcel(Parcel parcel) {
        this.parcel = parcel;}

    // status
    public ParcelStatus getStatus() {
        return status;}
    public void setStatus(ParcelStatus status) {
        this.status = status;}

    // location
    public PostOffice getLocation() {
        return location;}
    public void setLocation(PostOffice location) {
        this.location = location;}

    // statusDate
    public LocalDateTime getStatusDate() {
        return statusDate;}
    public void setStatusDate(LocalDateTime statusDate) {
        this.statusDate = statusDate;}

    // remarks
    public String getRemarks() {
        return remarks;}
    public void setRemarks(String remarks) {
        this.remarks = remarks;}
}
