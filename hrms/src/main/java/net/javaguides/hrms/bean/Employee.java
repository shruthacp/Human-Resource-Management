////package net.javaguides.hrms.bean;
////
////import java.io.Serializable;
////import java.util.Date;
////import java.text.SimpleDateFormat;
////import java.text.ParseException;
////
////public class Employee implements Serializable {
////    private String empCode;
////    private String empName;
////    private Date dob;
////    private String address;
////    private String email;
////    private String contactNo;
////    private String emergencyContact;
////    private String educationQualification;
////    private String department;
////    private String designation;
////    private Date dateOfResign;
////    private Date relievingDate;
////    private String nextCompany;
////
////    // ✅ New fields added for country and state
////    private String country;
////    private String state;
////
////    // Getters and setters
////    public String getEmpCode() { return empCode; }
////    public void setEmpCode(String empCode) { this.empCode = empCode; }
////
////    public String getEmpName() { return empName; }
////    public void setEmpName(String empName) { this.empName = empName; }
////
////    public Date getDob() { return dob; }
////    public void setDob(Date dob) { this.dob = dob; }
////
////    public String getAddress() { return address; }
////    public void setAddress(String address) { this.address = address; }
////
////    public String getEmail() { return email; }
////    public void setEmail(String email) { this.email = email; }
////
////    public String getContactNo() { return contactNo; }
////    public void setContactNo(String contactNo) { this.contactNo = contactNo; }
////
////    public String getEmergencyContact() { return emergencyContact; }
////    public void setEmergencyContact(String emergencyContact) { this.emergencyContact = emergencyContact; }
////
////    public String getEducationQualification() { return educationQualification; }
////    public void setEducationQualification(String educationQualification) { this.educationQualification = educationQualification; }
////
////    public String getDepartment() { return department; }
////    public void setDepartment(String department) { this.department = department; }
////
////    public String getDesignation() { return designation; }
////    public void setDesignation(String designation) { this.designation = designation; }
////
////    public Date getDateOfResign() { return dateOfResign; }
////    public void setDateOfResign(Date dateOfResign) { this.dateOfResign = dateOfResign; }
////
////    public Date getRelievingDate() { return relievingDate; }
////    public void setRelievingDate(Date relievingDate) { this.relievingDate = relievingDate; }
////
////    public String getNextCompany() { return nextCompany; }
////    public void setNextCompany(String nextCompany) { this.nextCompany = nextCompany; }
////
////    // ✅ Getters and setters for country and state
////    public String getCountry() { return country; }
////    public void setCountry(String country) { this.country = country; }
////
////    public String getState() { return state; }
////    public void setState(String state) { this.state = state; }
////
////    // Utility method to parse String to Date safely
////    public static Date parseDate(String dateStr) {
////        if (dateStr == null || dateStr.trim().isEmpty()) {
////            return null;
////        }
////        try {
////            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
////            return sdf.parse(dateStr);
////        } catch (ParseException e) {
////            e.printStackTrace();
////            return null;
////        }
////    }
////}
//
//
//
//
//


//package net.javaguides.hrms.bean;
//
//import java.io.Serializable;
//import java.util.Date;
//import java.text.SimpleDateFormat;
//import java.text.ParseException;
//
//public class Employee implements Serializable {
//    // Added serialVersionUID for version compatibility
//    private static final long serialVersionUID = 1L;
//
//    private String empCode;
//    private String empName;
//    private Date dob;
//    private String address;
//    private String email;
//    private String contactNo;
//    private String emergencyContact;
//    private String educationQualification;
//    private String department;
//    private String designation;
//    private Date dateOfResign;
//    private Date relievingDate;
//    private String nextCompany;
//    
//    // New fields added for country, state, and pincode
//    private String country;
//    private String state;
//    private String pincode;
//
//    // Getters and setters
//    public String getEmpCode() { return empCode; }
//    public void setEmpCode(String empCode) { this.empCode = empCode; }
//
//    public String getEmpName() { return empName; }
//    public void setEmpName(String empName) { this.empName = empName; }
//
//    public Date getDob() { return dob; }
//    public void setDob(Date dob) { this.dob = dob; }
//
//    public String getAddress() { return address; }
//    public void setAddress(String address) { this.address = address; }
//
//    public String getEmail() { return email; }
//    public void setEmail(String email) { this.email = email; }
//
//    public String getContactNo() { return contactNo; }
//    public void setContactNo(String contactNo) { this.contactNo = contactNo; }
//
//    public String getEmergencyContact() { return emergencyContact; }
//    public void setEmergencyContact(String emergencyContact) { this.emergencyContact = emergencyContact; }
//
//    public String getEducationQualification() { return educationQualification; }
//    public void setEducationQualification(String educationQualification) { this.educationQualification = educationQualification; }
//
//    public String getDepartment() { return department; }
//    public void setDepartment(String department) { this.department = department; }
//
//    public String getDesignation() { return designation; }
//    public void setDesignation(String designation) { this.designation = designation; }
//
//    public Date getDateOfResign() { return dateOfResign; }
//    public void setDateOfResign(Date dateOfResign) { this.dateOfResign = dateOfResign; }
//
//    public Date getRelievingDate() { return relievingDate; }
//    public void setRelievingDate(Date relievingDate) { this.relievingDate = relievingDate; }
//
//    public String getNextCompany() { return nextCompany; }
//    public void setNextCompany(String nextCompany) { this.nextCompany = nextCompany; }
//
//    // Getters and setters for country, state, and pincode
//    public String getCountry() { return country; }
//    public void setCountry(String country) { this.country = country; }
//
//    public String getState() { return state; }
//    public void setState(String state) { this.state = state; }
//
//    public String getPincode() { return pincode; }
//    public void setPincode(String pincode) { this.pincode = pincode; }
//
//    // Utility method to parse String to Date safely
//    public static Date parseDate(String dateStr) {
//        if (dateStr == null || dateStr.trim().isEmpty()) {
//            return null;
//        }
//        try {
//            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
//            return sdf.parse(dateStr);
//        } catch (ParseException e) {
//            e.printStackTrace();
//            return null;
//        }
//    }
//}
//








// added 21/04/25




//
//package net.javaguides.hrms.bean;
//
//import java.io.Serializable;
//import java.util.Date;
//import java.text.SimpleDateFormat;
//import java.text.ParseException;
//
//public class Employee implements Serializable {
//    private static final long serialVersionUID = 1L;
//
//    private String empCode;
//    private String empName;
//    private Date dob;
//    private String address;
//    private String email;
//    private String contactNo;
//    private String emergencyContact;
//    private String educationQualification;
//    private String department;
//    private String designation;
//    private Date dateOfResign;
//    private Date relievingDate;
//    private String nextCompany;
//    
//    // New fields
//    private String gender;
//    private String higherEducation;
//    private String specialization;
//    private Date prevEmpFromDate;
//    private Date prevEmpToDate;
//    private String referenceName;
//    private String referenceContact;
//
//    // Getters and setters for all fields
//    public String getEmpCode() { return empCode; }
//    public void setEmpCode(String empCode) { this.empCode = empCode; }
//
//    public String getEmpName() { return empName; }
//    public void setEmpName(String empName) { this.empName = empName; }
//
//    public Date getDob() { return dob; }
//    public void setDob(Date dob) { this.dob = dob; }
//
//    public String getAddress() { return address; }
//    public void setAddress(String address) { this.address = address; }
//
//    public String getEmail() { return email; }
//    public void setEmail(String email) { this.email = email; }
//
//    public String getContactNo() { return contactNo; }
//    public void setContactNo(String contactNo) { this.contactNo = contactNo; }
//
//    public String getEmergencyContact() { return emergencyContact; }
//    public void setEmergencyContact(String emergencyContact) { this.emergencyContact = emergencyContact; }
//
//    public String getEducationQualification() { return educationQualification; }
//    public void setEducationQualification(String educationQualification) { this.educationQualification = educationQualification; }
//
//    public String getDepartment() { return department; }
//    public void setDepartment(String department) { this.department = department; }
//
//    public String getDesignation() { return designation; }
//    public void setDesignation(String designation) { this.designation = designation; }
//
//    public Date getDateOfResign() { return dateOfResign; }
//    public void setDateOfResign(Date dateOfResign) { this.dateOfResign = dateOfResign; }
//
//    public Date getRelievingDate() { return relievingDate; }
//    public void setRelievingDate(Date relievingDate) { this.relievingDate = relievingDate; }
//
//    public String getNextCompany() { return nextCompany; }
//    public void setNextCompany(String nextCompany) { this.nextCompany = nextCompany; }
//
//    // Getters and setters for new fields
//    public String getGender() { return gender; }
//    public void setGender(String gender) { this.gender = gender; }
//
//    public String getHigherEducation() { return higherEducation; }
//    public void setHigherEducation(String higherEducation) { this.higherEducation = higherEducation; }
//
//    public String getSpecialization() { return specialization; }
//    public void setSpecialization(String specialization) { this.specialization = specialization; }
//
//    public Date getPrevEmpFromDate() { return prevEmpFromDate; }
//    public void setPrevEmpFromDate(Date prevEmpFromDate) { this.prevEmpFromDate = prevEmpFromDate; }
//
//    public Date getPrevEmpToDate() { return prevEmpToDate; }
//    public void setPrevEmpToDate(Date prevEmpToDate) { this.prevEmpToDate = prevEmpToDate; }
//
//    public String getReferenceName() { return referenceName; }
//    public void setReferenceName(String referenceName) { this.referenceName = referenceName; }
//
//    public String getReferenceContact() { return referenceContact; }
//    public void setReferenceContact(String referenceContact) { this.referenceContact = referenceContact; }
//
//    // Utility method to parse String to Date safely
//    public static Date parseDate(String dateStr) {
//        if (dateStr == null || dateStr.trim().isEmpty()) {
//            return null;
//        }
//        try {
//            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
//            return sdf.parse(dateStr);
//        } catch (ParseException e) {
//            e.printStackTrace();
//            return null;
//        }
//    }
//}

























package net.javaguides.hrms.bean;

import java.io.Serializable;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.text.ParseException;

public class Employee implements Serializable {
    // Added serialVersionUID for version compatibility
    private static final long serialVersionUID = 1L;

    private String empCode;
    private String empName;
    private Date dob;
    private String address;
    private String email;
    private String contactNo;
    private String emergencyContact;
    private String educationQualification;
    private String department;
    private String designation;
    private Date dateOfResign;
    private Date relievingDate;
    private String nextCompany;
    
    // New fields added for country, state, and pincode
    private String country;
    private String state;
    private String pincode;

    // Additional new fields
    private String gender;
    private String higherEducation;
    private String specialization;
    private Date prevEmpFromDate;
    private Date prevEmpToDate;
    private String referenceName;
    private String referenceContact;

    // Getters and setters
    public String getEmpCode() { return empCode; }
    public void setEmpCode(String empCode) { this.empCode = empCode; }

    public String getEmpName() { return empName; }
    public void setEmpName(String empName) { this.empName = empName; }

    public Date getDob() { return dob; }
    public void setDob(Date dob) { this.dob = dob; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getContactNo() { return contactNo; }
    public void setContactNo(String contactNo) { this.contactNo = contactNo; }

    public String getEmergencyContact() { return emergencyContact; }
    public void setEmergencyContact(String emergencyContact) { this.emergencyContact = emergencyContact; }

    public String getEducationQualification() { return educationQualification; }
    public void setEducationQualification(String educationQualification) { this.educationQualification = educationQualification; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public Date getDateOfResign() { return dateOfResign; }
    public void setDateOfResign(Date dateOfResign) { this.dateOfResign = dateOfResign; }

    public Date getRelievingDate() { return relievingDate; }
    public void setRelievingDate(Date relievingDate) { this.relievingDate = relievingDate; }

    public String getNextCompany() { return nextCompany; }
    public void setNextCompany(String nextCompany) { this.nextCompany = nextCompany; }

    // Getters and setters for country, state, and pincode
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getPincode() { return pincode; }
    public void setPincode(String pincode) { this.pincode = pincode; }

    // New methods for gender, higher education, specialization, etc.
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getHigherEducation() { return higherEducation; }
    public void setHigherEducation(String higherEducation) { this.higherEducation = higherEducation; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public Date getPrevEmpFromDate() { return prevEmpFromDate; }
    public void setPrevEmpFromDate(Date prevEmpFromDate) { this.prevEmpFromDate = prevEmpFromDate; }

    public Date getPrevEmpToDate() { return prevEmpToDate; }
    public void setPrevEmpToDate(Date prevEmpToDate) { this.prevEmpToDate = prevEmpToDate; }

    public String getReferenceName() { return referenceName; }
    public void setReferenceName(String referenceName) { this.referenceName = referenceName; }

    public String getReferenceContact() { return referenceContact; }
    public void setReferenceContact(String referenceContact) { this.referenceContact = referenceContact; }

    // Utility method to parse String to Date safely
    public static Date parseDate(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return null;
        }
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            return sdf.parse(dateStr);
        } catch (ParseException e) {
            e.printStackTrace();
            return null;
        }
    }
}
