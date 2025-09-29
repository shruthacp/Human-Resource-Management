package net.javaguides.hrms.bean;

public class HolidayGroup {
    private int groupId;
    private String groupName;

    public HolidayGroup() {
    }

    public HolidayGroup(int groupId, String groupName) {
        this.groupId = groupId;
        this.groupName = groupName;
    }

    public int getGroupId() {
        return groupId;
    }

    public void setGroupId(int groupId) {
        this.groupId = groupId;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }
}
