$(document).ready(function () {
    loadGroups();
    loadHolidays();
    populateYearFilter();

    $("#holidayForm").submit(function (event) {
        event.preventDefault();
        saveHoliday();
    });

    $("#groupForm").submit(function (event) {
        event.preventDefault();
        saveGroup();
    });

    $('#groupList').on('click', '.list-group-item', function () {
        $('#groupList .list-group-item').removeClass('active');
        $(this).addClass('active');
        loadHolidays($(this).data('group-id'));
    });
});

function loadGroups() {
    $.get("HolidayGroupServlet", { action: "list" }, function (groups) {
        let groupList = $("#groupList");
        groupList.empty();
        groups.forEach(group => {
            groupList.append(`<li class="list-group-item pointer" data-group-id="${group.id}">${group.name}</li>`);
        });
    });
}

function loadHolidays(groupId = null) {
    let params = { action: "list" };
    if (groupId) {
        params.groupId = groupId;
    }
    $.get("HolidayServlet", params, function (holidays) {
        let tbody = $("#holidayTableBody");
        tbody.empty();
        holidays.forEach(holiday => {
            tbody.append(`
                <tr data-id="${holiday.id}" class="pointer" onclick="selectHoliday(this)">
                    <td>${holiday.name}</td>
                    <td>${holiday.date}</td>
                    <td>${holiday.description}</td>
                </tr>
            `);
        });
    });
}

function populateYearFilter() {
    let currentYear = new Date().getFullYear();
    let yearFilter = $("#yearFilter");
    yearFilter.empty();
    for (let year = currentYear - 5; year <= currentYear + 5; year++) {
        yearFilter.append(`<option value="${year}" ${year === currentYear ? 'selected' : ''}>${year}</option>`);
    }
}

function filterByYear() {
    let selectedYear = $("#yearFilter").val();
    $.get("HolidayServlet", { action: "list", year: selectedYear }, function (holidays) {
        let tbody = $("#holidayTableBody");
        tbody.empty();
        holidays.forEach(holiday => {
            tbody.append(`
                <tr data-id="${holiday.id}" class="pointer" onclick="selectHoliday(this)">
                    <td>${holiday.name}</td>
                    <td>${holiday.date}</td>
                    <td>${holiday.description}</td>
                </tr>
            `);
        });
    });
}

function saveHoliday() {
    let formData = {
        action: $("#holidayId").val() ? "edit" : "add",
        id: $("#holidayId").val(),
        name: $("#holidayName").val(),
        date: $("#holidayDate").val(),
        description: $("#holidayDescription").val()
    };

    $.post("HolidayServlet", formData, function () {
        $("#holidayModal").modal('hide');
        loadHolidays(getSelectedGroupId());
        showToast("Holiday saved successfully!");
    });
}

function saveGroup() {
    let formData = {
        action: $("#groupAction").val(),
        id: $("#groupId").val(),
        name: $("#groupName").val()
    };

    $.post("HolidayGroupServlet", formData, function () {
        $("#groupModal").modal('hide');
        loadGroups();
        showToast("Group saved successfully!");
    });
}

function deleteGroup() {
    let selectedGroup = $("#groupList .active");
    if (!selectedGroup.length) {
        alert("Please select a group to delete.");
        return;
    }

    if (confirm("Are you sure you want to delete this group?")) {
        $.post("HolidayGroupServlet", { action: "delete", id: selectedGroup.data('group-id') }, function () {
            loadGroups();
            loadHolidays();
            showToast("Group deleted successfully!");
        });
    }
}

function deleteHoliday() {
    let selectedHoliday = $("#holidayTableBody tr.table-primary");
    if (!selectedHoliday.length) {
        alert("Please select a holiday to delete.");
        return;
    }

    if (confirm("Are you sure you want to delete this holiday?")) {
        $.post("HolidayServlet", { action: "delete", id: selectedHoliday.data('id') }, function () {
            loadHolidays(getSelectedGroupId());
            showToast("Holiday deleted successfully!");
        });
    }
}

function openGroupModal(action) {
    $("#groupForm")[0].reset();
    $("#groupAction").val(action);
    if (action === "edit") {
        let selectedGroup = $("#groupList .active");
        if (!selectedGroup.length) {
            alert("Please select a group to edit.");
            return;
        }
        $("#groupId").val(selectedGroup.data('group-id'));
        $("#groupName").val(selectedGroup.text());
    }
    $("#groupModal").modal('show');
}

function openHolidayModal(action) {
    $("#holidayForm")[0].reset();
    if (action === "edit") {
        let selectedHoliday = $("#holidayTableBody tr.table-primary");
        if (!selectedHoliday.length) {
            alert("Please select a holiday to edit.");
            return;
        }
        $("#holidayId").val(selectedHoliday.data('id'));
        $("#holidayName").val(selectedHoliday.find('td:eq(0)').text());
        $("#holidayDate").val(selectedHoliday.find('td:eq(1)').text());
        $("#holidayDescription").val(selectedHoliday.find('td:eq(2)').text());
    } else {
        $("#holidayId").val('');
    }
    $("#holidayModal").modal('show');
}

function selectHoliday(row) {
    $("#holidayTableBody tr").removeClass('table-primary');
    $(row).addClass('table-primary');
}

function getSelectedGroupId() {
    return $("#groupList .active").data('group-id');
}

function showToast(message) {
    $("#toastMessage").text(message);
    $("#successToast").toast('show');
}
