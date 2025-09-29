<%-- <%@ page import="java.util.*, net.javaguides.hrms.bean.Holiday" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Holiday Calendar</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"/>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 0;
            padding: 0;
        }
        .container {
            padding: 20px;
            display: flex;
        }
        .panel {
            border: 1px solid #ccc;
            border-radius: 5px;
            padding: 15px;
            margin-right: 20px;
            width: 25%;
        }
        .panel table {
            width: 100%;
        }
        .table-wrapper {
            border: 1px solid #ccc;
            border-radius: 5px;
            padding: 15px;
            width: 70%;
        }
        .table-wrapper table {
            width: 100%;
            border-collapse: collapse;
        }
        .table-wrapper th, .table-wrapper td {
            padding: 8px;
            text-align: left;
            border: 1px solid #ccc;
        }
        .top-bar {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 10px;
        }
        #addModal {
            display: none;
            position: fixed;
            top: 20%;
            left: 30%;
            background: #fff;
            border: 1px solid #ccc;
            padding: 20px;
            z-index: 1000;
        }
        .modal-background {
            position: fixed;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            background: rgba(0, 0, 0, 0.5);
            z-index: 999;
            display: none;
        }
    </style>
</head>
<body>
    <h2 style="padding: 15px;">Holiday Calendar</h2>
    <div class="container">
        <!-- Left Panel: Holiday Group -->
        <div class="panel">
            <h3>Holiday Group</h3>
           <form action="HolidayServlet" method="post">
    <input type="text" name="groupName" placeholder="Enter group name">
    <button type="submit" name="action" value="addGroup">Create Group</button>
</form>

            <br/>
            <table class="table table-bordered table-striped">
                <thead>
                    <tr><th>Name</th></tr>
                </thead>
                <tbody>
                    <c:forEach var="group" items="${holidayGroups}">
                        <tr>
                            <td>${group}</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>

        <!-- Right Panel: Holiday List -->
        <div class="table-wrapper">
            <div class="top-bar">
                <div>
                    <button class="btn btn-primary" onclick="document.getElementById('addModal').style.display='block'; document.getElementById('modalBackground').style.display='block'">New Holiday</button>
                </div>
                <div>
                    <form method="get" action="holiday" class="d-flex align-items-center">
                        <label for="year" class="me-2 fw-bold">Year:</label>
                        <select name="year" id="year" onchange="this.form.submit()" class="form-select form-select-sm" style="width: auto;">
                            <c:forEach var="y" items="${years}">
                                <option value="${y}" ${y == selectedYear ? 'selected' : ''}>${y}</option>
                            </c:forEach>
                        </select>
                    </form>
                </div>
            </div>
            <table class="table table-bordered table-striped">
                <thead>
                    <tr>
                        <th>Holiday</th>
                        <th>Date</th>
                        <th>Description</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="holiday" items="${holidayList}">
                        <tr>
                            <td>${holiday.holidayName}</td>
                            <td>${holiday.holidayDate}</td>
                            <td>${holiday.description}</td>
                            <td>
                                <form action="holiday" method="post" style="display:inline;">
                                    <input type="hidden" name="action" value="delete"/>
                                    <input type="hidden" name="id" value="${holiday.id}" />
                                    <button type="submit" class="btn btn-danger btn-sm" onclick="return confirm('Are you sure you want to delete this holiday?');">Delete</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>

    <!-- Modal Background (Hidden by default) -->
    <div id="modalBackground" class="modal-background" onclick="document.getElementById('addModal').style.display='none'; document.getElementById('modalBackground').style.display='none'"></div>

    <!-- Modal for adding holidays -->
    <div id="addModal">
        <form action="holiday" method="post">
            <input type="hidden" name="action" value="add" />
            <div class="mb-3">
                <label for="holidayName" class="form-label">Holiday Name</label>
                <input type="text" class="form-control" name="holidayName" id="holidayName" required />
            </div>
            <div class="mb-3">
                <label for="holidayDate" class="form-label">Date</label>
                <input type="date" class="form-control" name="holidayDate" id="holidayDate" required />
            </div>
            <div class="mb-3">
                <label for="description" class="form-label">Description</label>
                <input type="text" class="form-control" name="description" id="description" />
            </div>
            <div class="mb-3">
                <label for="year" class="form-label">Year</label>
                <select class="form-select" name="year" id="year" required>
                    <c:forEach var="y" items="${years}">
                        <option value="${y}" ${y == selectedYear ? 'selected' : ''}>${y}</option>
                    </c:forEach>
                    <!-- Static fallback -->
                    <option value="2025">2025</option>
                    <option value="2026">2026</option>
                </select>
            </div>
            <button type="submit" class="btn btn-success">Save</button>
            <button type="button" class="btn btn-secondary" onclick="document.getElementById('addModal').style.display='none'; document.getElementById('modalBackground').style.display='none'">Cancel</button>
        </form>
    </div>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
 --%>
 
 <%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Holiday Calendar</title>
    <link rel="stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
    <style>
        .table-container { height: 500px; overflow-y: auto; }
        .pointer { cursor: pointer; }
        .highlight { background-color: #d9edf7; }
    </style>
</head>
<body>

<div class="container-fluid mt-3">
    <h3>Holiday Calendar</h3>
    <div class="row">
        <!-- Holiday Group Section -->
        <div class="col-md-4">
            <h5>Holiday Group</h5>
            <button class="btn btn-success btn-sm mb-2" onclick="openGroupModal('add')">New</button>
            <button class="btn btn-primary btn-sm mb-2" onclick="openGroupModal('edit')">Edit</button>
            <button class="btn btn-danger btn-sm mb-2" onclick="deleteGroup()">Remove</button>
            <ul class="list-group" id="groupList"></ul>
        </div>

        <!-- Holidays List Section -->
        <div class="col-md-8">
            <h5>Holidays</h5>
            <div class="d-flex justify-content-between mb-2">
                <div>
                    <button class="btn btn-success btn-sm" onclick="openHolidayModal('add')">New</button>
                    <button class="btn btn-primary btn-sm" onclick="openHolidayModal('edit')">Edit</button>
                    <button class="btn btn-danger btn-sm" onclick="deleteHoliday()">Remove</button>
                </div>
                <div>
                    <label>Year: </label>
                    <select id="yearFilter" class="form-control d-inline-block w-auto" onchange="filterByYear()"></select>
                </div>
            </div>
            <div class="table-responsive table-container">
                <table class="table table-bordered table-hover">
                    <thead>
                        <tr>
                            <th>Holiday</th>
                            <th>Date</th>
                            <th>Description</th>
                        </tr>
                    </thead>
                    <tbody id="holidayTableBody"></tbody>
                </table>
            </div>
        </div>
    </div>
</div>

<!-- Holiday Modal -->
<div class="modal" id="holidayModal" tabindex="-1" role="dialog">
    <div class="modal-dialog" role="document">
        <div class="modal-content">
            <form id="holidayForm">
                <div class="modal-header">
                    <h5 class="modal-title">Add/Edit Holiday</h5>
                    <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                        <span>&times;</span>
                    </button>
                </div>
                <div class="modal-body">
                    <input type="hidden" id="holidayId" name="holidayId">
                    <div class="form-group">
                        <label>Holiday Name</label>
                        <input type="text" class="form-control" id="holidayName" name="holidayName" required>
                    </div>
                    <div class="form-group">
                        <label>Date</label>
                        <input type="date" class="form-control" id="holidayDate" name="holidayDate" required>
                    </div>
                    <div class="form-group">
                        <label>Description</label>
                        <textarea class="form-control" id="holidayDescription" name="holidayDescription"></textarea>
                    </div>
                    <input type="hidden" id="groupIdForHoliday" name="groupId">
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-dismiss="modal">Close</button>
                    <button type="submit" class="btn btn-primary">Save</button>
                </div>
            </form>
        </div>
    </div>
</div>

<!-- Group Modal -->
<div class="modal" id="groupModal" tabindex="-1" role="dialog">
    <div class="modal-dialog" role="document">
        <div class="modal-content">
            <form id="groupForm" method="post" action="HolidayGroupServlet">
                <div class="modal-header">
                    <h5 class="modal-title" id="groupModalTitle">Add Group</h5>
                    <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                        <span>&times;</span>
                    </button>
                </div>
                <div class="modal-body">
                    <input type="hidden" id="groupId" name="groupId">
                    <div class="form-group">
                        <label>Group Name</label>
                        <input type="text" class="form-control" id="groupName" name="groupName" required>
                    </div>
                    <input type="hidden" id="groupAction" name="action">
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-dismiss="modal">Close</button>
                    <button type="submit" class="btn btn-primary">Save</button>
                </div>
            </form>
        </div>
    </div>
</div>

<!-- Toast Notification -->
<div aria-live="polite" aria-atomic="true" style="position: fixed; bottom: 1rem; right: 1rem; z-index: 9999;">
    <div class="toast" id="successToast" data-delay="3000">
        <div class="toast-header">
            <strong class="mr-auto text-success">Success</strong>
            <button type="button" class="ml-2 mb-1 close" data-dismiss="toast" aria-label="Close">
                <span>&times;</span>
            </button>
        </div>
        <div class="toast-body" id="toastMessage">
            Operation completed successfully.
        </div>
    </div>
</div>

<!-- Scripts -->
<script src="https://code.jquery.com/jquery-3.5.1.min.js"></script>
<script src="https://maxcdn.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>

<!-- Inline JavaScript -->
<script>
// Global Variables
let selectedGroupId = null;
let selectedHolidayId = null;

// Initial Load
$(document).ready(function() {
    loadGroups();
    loadYears();
    $("#holidayForm").submit(saveHoliday);
});

// Load Holiday Groups
function loadGroups() {
    $.get('HolidayGroupServlet?action=list', function(data) {
        $('#groupList').empty();
        data.forEach(group => {
            $('#groupList').append(`<li class="list-group-item pointer" onclick="selectGroup(${group.id})">${group.name}</li>`);
        });
    });
}

// Load Holidays for selected group
function loadHolidays(groupId) {
    $.get('HolidayServlet?action=list&groupId=' + groupId, function(data) {
        $('#holidayTableBody').empty();
        data.forEach(holiday => {
            $('#holidayTableBody').append(`<tr class="pointer" onclick="selectHoliday(${holiday.id})">
                <td>${holiday.name}</td>
                <td>${holiday.date}</td>
                <td>${holiday.description || ''}</td>
            </tr>`);
        });
    });
}

// Select Group
function selectGroup(id) {
    selectedGroupId = id;
    $("#groupList .list-group-item").removeClass("highlight");
    $(`#groupList .list-group-item:nth-child(${id})`).addClass("highlight");
    loadHolidays(id);
}

// Select Holiday
function selectHoliday(id) {
    selectedHolidayId = id;
    $("#holidayTableBody tr").removeClass("highlight");
    $(`#holidayTableBody tr:nth-child(${id})`).addClass("highlight");
}

// Open Group Modal
function openGroupModal(action) {
    if (action === 'edit' && !selectedGroupId) {
        alert('Please select a group to edit.');
        return;
    }
    $("#groupForm")[0].reset();
    $("#groupAction").val(action);
    $("#groupId").val(selectedGroupId || '');
    $("#groupModalTitle").text(action === 'add' ? 'Add Group' : 'Edit Group');
    $("#groupModal").modal('show');
}

// Open Holiday Modal
function openHolidayModal(action) {
    if (!selectedGroupId) {
        alert('Please select a group first.');
        return;
    }
    if (action === 'edit' && !selectedHolidayId) {
        alert('Please select a holiday to edit.');
        return;
    }
    $("#holidayForm")[0].reset();
    $("#holidayId").val(selectedHolidayId || '');
    $("#groupIdForHoliday").val(selectedGroupId);
    $("#holidayModal").modal('show');
}

// Save Holiday (Add/Edit)
function saveHoliday(e) {
    e.preventDefault();
    const data = {
        id: $("#holidayId").val(),
        name: $("#holidayName").val(),
        date: $("#holidayDate").val(),
        description: $("#holidayDescription").val(),
        groupId: $("#groupIdForHoliday").val()
    };
    $.post('HolidayServlet', data, function(response) {
        $("#holidayModal").modal('hide');
        showToast('Holiday saved successfully!');
        loadHolidays(selectedGroupId);
    });
}

// Delete Holiday
function deleteHoliday() {
    if (!selectedHolidayId) {
        alert('Please select a holiday to delete.');
        return;
    }
    if (confirm('Are you sure you want to delete this holiday?')) {
        $.post('HolidayServlet', { action: 'delete', id: selectedHolidayId }, function(response) {
            showToast('Holiday deleted successfully!');
            loadHolidays(selectedGroupId);
        });
    }
}

// Delete Group
function deleteGroup() {
    if (!selectedGroupId) {
        alert('Please select a group to delete.');
        return;
    }
    if (confirm('Are you sure you want to delete this group?')) {
        $.post('HolidayGroupServlet', { action: 'delete', id: selectedGroupId }, function(response) {
            showToast('Group deleted successfully!');
            selectedGroupId = null;
            loadGroups();
            $('#holidayTableBody').empty();
        });
    }
}

// Load Year filter options
function loadYears() {
    const yearSelect = $("#yearFilter");
    const currentYear = new Date().getFullYear();
    for (let i = currentYear - 5; i <= currentYear + 5; i++) {
        yearSelect.append(`<option value="${i}">${i}</option>`);
    }
}

// Filter by Year
function filterByYear() {
    const year = $("#yearFilter").val();
    // You can add backend filter call here if needed
}

// Show Toast
function showToast(message) {
    $("#toastMessage").text(message);
    $("#successToast").toast('show');
}
</script>

</body>
</html>
