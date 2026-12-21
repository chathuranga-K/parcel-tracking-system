package io.github.chathuranga_K.parcel_tracking_system.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class PostOffice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private String district;
    private String province;
    private String contactNumber;
    private boolean active;

    // default constructor
    public PostOffice() {}

    // parameterized constructor
    public PostOffice(long id, String name, String district, String province, String contactNumber, boolean active) {
        this.id = id;
        this.name = name;
        this.district = district;
        this.province = province;
        this.contactNumber = contactNumber;
        this.active = active;
    }

    // ID
    public long getId() {
        return id;}
    public void setId(long id) {
        this.id = id;}

    // Name
    public String getName() {
        return name;}
    public void setName(String name) {
        this.name = name;}

    // District
    public String getDistrict() {
        return district;}
    public void setDistrict(String district) {
        this.district = district;}

    // Province
    public String getProvince() {
        return province;}
    public void setProvince(String province) {
        this.province = province;}

    // Contact Number
    public String getContactNumber() {
        return contactNumber;}
    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;}

    // Active
    public boolean isActive() {
        return active;}
    public void setActive(boolean active) {
        this.active = active;}

}
