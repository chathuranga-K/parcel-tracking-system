package io.github.chathuranga_K.parcel_tracking_system.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Pattern;

@Entity
public class PostOffice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String district;
    private String province;
    @Pattern(regexp = "^0\\d{9}$", message = "Contact number must be a 10 digit number starting with 0")
    private String contactNumber;
    private boolean isActive = true;

    // default constructor
    public PostOffice() {}

    // parameterized constructor
    public PostOffice(Long id, String name, String district, String province, String contactNumber, boolean isActive) {
        this.id = id;
        this.name = name;
        this.district = district;
        this.province = province;
        this.contactNumber = contactNumber;
        this.isActive = isActive;
    }

    // ID
    public Long getId() {
        return id;}
    public void setId(Long id) {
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
    public boolean getIsActive() {
        return isActive;}
    public void setIsActive(boolean active) {
        this.isActive = active;}

}
