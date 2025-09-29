//package net.javaguides.hrms.bean;
//
////public class Holiday {
////    private int id;
////    private String holidayName;
////    private String holidayDate;
////    private String description;
////    private int year;  // New field for year
////    private String groupName;  // New field for group name
////
////    // Getters and Setters
////    public int getId() { 
////        return id; 
////    }
////
////    public void setId(int id) { 
////        this.id = id; 
////    }
////
////    public String getHolidayName() { 
////        return holidayName; 
////    }
////
////    public void setHolidayName(String holidayName) { 
////        this.holidayName = holidayName; 
////    }
////
////    public String getHolidayDate() { 
////        return holidayDate; 
////    }
////
////    public void setHolidayDate(String holidayDate) { 
////        this.holidayDate = holidayDate; 
////    }
////
////    public String getDescription() { 
////        return description; 
////    }
////
////    public void setDescription(String description) { 
////        this.description = description; 
////    }
////
////    public int getYear() { 
////        return year; 
////    }
////
////    public void setYear(int year) { 
////        this.year = year; 
////    }
////
////    public String getGroupName() { 
////        return groupName; 
////    }
////
////    public void setGroupName(String groupName) { 
////        this.groupName = groupName; 
////    }
////}
//
//
//
//
//import java.sql.Date;
//
//public class Holiday {
//    private int id;
//    private String name;
//    private Date date;
//    private String description;
//    private int groupId;
//
//    public Holiday() {}
//
//    public Holiday(int id, String name, Date date, String description, int groupId) {
//        this.id = id;
//        this.name = name;
//        this.date = date;
//        this.description = description;
//        this.groupId = groupId;
//    }
//
//    // Getters & Setters
//    public int getId() { return id; }
//    public void setId(int id) { this.id = id; }
//
//    public String getName() { return name; }
//    public void setName(String name) { this.name = name; }
//
//    public Date getDate() { return date; }
//    public void setDate(Date date) { this.date = date; }
//
//    public String getDescription() { return description; }
//    public void setDescription(String description) { this.description = description; }
//
//    public int getGroupId() { return groupId; }
//    public void setGroupId(int groupId) { this.groupId = groupId; }
//}























package net.javaguides.hrms.bean;



import java.util.Date;

public class Holiday {
    private int id;
    private String title;
    private Date date;
    private String description;

    public Holiday() {
        // Empty constructor
    }

    public Holiday(int id, String title, Date date, String description) {
        this.id = id;
        this.title = title;
        this.date = date;
        this.description = description;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
