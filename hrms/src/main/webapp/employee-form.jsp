<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="net.javaguides.hrms.bean.Employee" %>
<%
    Employee emp = (Employee) request.getAttribute("emp");
    String message = (String) request.getAttribute("message");
    String selectedMode = request.getParameter("mode");
    if (selectedMode == null) selectedMode = (String) request.getAttribute("mode");
    if (selectedMode == null) selectedMode = "Add";
%>
<!DOCTYPE html>
<html>
<head>
    <title>Employee Form</title>
    <!-- Bootstrap & jQuery -->
    <link rel="stylesheet" href="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/css/bootstrap.min.css">
    <script src="https://code.jquery.com/jquery-3.5.1.min.js"></script>
    <script src="https://stackpath.bootstrapcdn.com/bootstrap/4.5.2/js/bootstrap.min.js"></script>

    <style>
    body {
        font-family: 'Segoe UI', sans-serif;
        background-color: #f4f6f9;
        padding: 30px;
    }
    .form-container {
        max-width: 600px;  /* Reduced width */
        margin: auto;
        background: #fff;
        padding: 20px;  /* Reduced padding */
        border-radius: 10px;  /* Slightly smaller radius */
        box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
        animation: fadeIn 1s ease-in;
    }
    @keyframes fadeIn {
        from { opacity: 0; transform: translateY(20px); }
        to { opacity: 1; transform: translateY(0); }
    }
    h2, h4, h5 {
        color: green;
    }
    h2 {
        font-family: 'Quicksand', sans-serif;
        font-weight: 600;
        color: #2e7d32;
        text-align: center;
        text-transform: uppercase;
        letter-spacing: 2px;
        margin-bottom: 20px;  /* Reduced margin */
    }
    .form-group label {
        font-weight: 600;
        color: #333;
    }
    .form-control:focus {
        border-color: #66bb6a;
        box-shadow: 0 0 0 0.2rem rgba(102, 187, 106, 0.25);
    }
    .btn-primary, .btn-success {
        background-color: #2e7d32;
        border-color: #2e7d32;
    }
    .btn-primary:hover, .btn-success:hover {
        background-color: #1b5e20;
        border-color: #1b5e20;
    }
    .btn-warning:hover {
        background-color: #f0ad4e;
    }
    .btn-danger:hover {
        background-color: #c9302c;
    }
    .message {
        color: red;
        font-weight: bold;
        text-align: center;
    }
    .mode-buttons .btn {
        margin: 0 8px;
    }
    .required-star {
        color: red;
        font-weight: bold;
    }
    select.form-control {
        cursor: pointer;
    }
</style>

    <script>
        function updateStates(selectedState = '') {
            var country = document.getElementById("country").value;
            var stateSelect = document.getElementById("state");
            stateSelect.innerHTML = "<option value=''>Select State</option>";

            var states = [];
            if (country === "India") {
                states = ["Andhra Pradesh", "Arunachal Pradesh", "Assam", "Bihar", "Chhattisgarh",
                    "Goa", "Gujarat", "Haryana", "Himachal Pradesh", "Jharkhand",
                    "Karnataka", "Kerala", "Madhya Pradesh", "Maharashtra", "Manipur",
                    "Meghalaya", "Mizoram", "Nagaland", "Odisha", "Punjab",
                    "Rajasthan", "Sikkim", "Tamil Nadu", "Telangana", "Tripura",
                    "Uttar Pradesh", "Uttarakhand", "West Bengal", "Delhi", "Puducherry"];
            } else if (country === "USA") {
                states = ["Alabama", "Alaska", "Arizona", "Arkansas", "California",
                    "Colorado", "Connecticut", "Delaware", "Florida", "Georgia",
                    "Hawaii", "Idaho", "Illinois", "Indiana", "Iowa",
                    "Kansas", "Kentucky", "Louisiana", "Maine", "Maryland",
                    "Massachusetts", "Michigan", "Minnesota", "Mississippi", "Missouri",
                    "Montana", "Nebraska", "Nevada", "New Hampshire", "New Jersey",
                    "New Mexico", "New York", "North Carolina", "North Dakota", "Ohio",
                    "Oklahoma", "Oregon", "Pennsylvania", "Rhode Island", "South Carolina",
                    "South Dakota", "Tennessee", "Texas", "Utah", "Vermont",
                    "Virginia", "Washington", "West Virginia", "Wisconsin", "Wyoming"];
            } else if (country === "UK") {
                states = ["England", "Scotland", "Wales", "Northern Ireland"];
            } else if (country === "Canada") {
                states = ["Alberta", "British Columbia", "Manitoba", "New Brunswick", "Newfoundland and Labrador",
                    "Nova Scotia", "Ontario", "Prince Edward Island", "Quebec", "Saskatchewan",
                    "Northwest Territories", "Nunavut", "Yukon"];
            }

            states.forEach(function(state) {
                var option = document.createElement("option");
                option.value = state;
                option.textContent = state;
                if (state === selectedState) {
                    option.selected = true;
                }
                stateSelect.appendChild(option);
            });
        }

        window.onload = function() {
            <% if (emp != null && emp.getCountry() != null) { %>
                document.getElementById("country").value = "<%= emp.getCountry() %>";
                updateStates("<%= emp.getState() %>");
            <% } %>
        };

        function setMode(mode) {
            document.getElementById("fetchMode").value = mode;
            document.getElementById("modalTitle").textContent = mode + " Employee";
        }
    </script>
</head>
<body>

<div class="form-container">

    <h2 class="text-center mb-4"> Employee Master</h2>



    <!-- Mode Buttons -->
    <div class="mode-buttons text-center mb-4">
        <form method="get" action="employee-form.jsp" class="d-inline">
            <input type="hidden" name="mode" value="Add">
            <input type="submit" class="btn btn-primary" value="Add">
        </form>
        <button class="btn btn-primary" data-toggle="modal" data-target="#fetchModal" onclick="setMode('Modify')">Modify</button>
        <button class="btn btn-primary" data-toggle="modal" data-target="#fetchModal" onclick="setMode('View')">View</button>
    </div>

    <!-- Modal for View/Modify -->
    <div class="modal fade" id="fetchModal" tabindex="-1" role="dialog" aria-labelledby="fetchModalLabel" aria-hidden="true">
        <div class="modal-dialog modal-dialog-centered" role="document">
            <form method="post" action="FetchEmployeeServlet" class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title" id="modalTitle">Fetch Employee</h5>
                    <button type="button" class="close" data-dismiss="modal" aria-label="Close"><span>&times;</span></button>
                </div>
                <div class="modal-body">
                    <label for="empCode">Enter Employee Code:<span class="required-star">*</span></label>
                    <input type="text" name="empCode" id="empCode" class="form-control" required>
                    <input type="hidden" name="mode" id="fetchMode" value="">
                </div>
                <div class="modal-footer">
                    <button type="submit" class="btn btn-success">Fetch</button>
                    <button type="button" class="btn btn-secondary" data-dismiss="modal">Cancel</button>
                </div>
            </form>
        </div>
    </div>

    <h4 class="text-center mb-4 text-uppercase font-weight-bold text-success">
        <%= selectedMode %> Employee Details
    </h4>
    
    
    <form method="post" action="RegisterEmployeeServlet">
        <input type="hidden" name="actionType" value="<%= selectedMode %>">

        <%-- <!-- Personal Details -->
        <h5 class="mb-3 text-secondary border-bottom pb-2">Personal Information</h5>
        <div class="form-row">
            <div class="form-group col-md-6">
                <label>Emp Code: <span style="color: red;">*</span></label>
                <input type="text" class="form-control" name="empCode"
                       value="<%= emp != null ? emp.getEmpCode() : "" %>"
                       <%= "View".equals(selectedMode) ? "readonly" : "required" %>>
            </div>
            <div class="form-group col-md-6">
                <label>Emp Name: <span style="color: red;">*</span></label>
                <input type="text" class="form-control" name="empName"
                       value="<%= emp != null ? emp.getEmpName() : "" %>"
                       <%= "View".equals(selectedMode) ? "readonly" : "required" %>>
            </div>
        </div>

        <div class="form-row">
            <div class="form-group col-md-6">
                <label>DOB: <span style="color: red;">*</span></label>
                <input type="date" class="form-control" name="dob"
                       value="<%= emp != null && emp.getDob() != null ? emp.getDob() : "" %>"
                       <%= "View".equals(selectedMode) ? "readonly" : "required" %>>
            </div>
            
            
            
            
            <div class="form-group col-md-6">
                <label>Contact No: <span style="color: red;">*</span></label>
                <input type="text" class="form-control" name="contactNo"
                       value="<%= emp != null ? emp.getContactNo() : "" %>"
                       <%= "View".equals(selectedMode) ? "readonly" : "required" %>>
            </div>
        </div>
        
        <div class="form-group">
    <label>Address:<span style="color:red;">*</span></label>
    <input type="text" class="form-control" name="address"
           value="<%= emp != null ? emp.getAddress() : "" %>"
           <%= "View".equals(selectedMode) ? "readonly" : "required" %>>
</div>



        
        
     

        <div class="form-row">
            <div class="form-group col-md-6">
                <label>Country: <span style="color: red;">*</span></label>
                <select class="form-control" name="country" id="country"
                        <%= "View".equals(selectedMode) ? "disabled" : "required" %>
                        onchange="updateStates()">
                    <option value="">Select Country</option>
                    <option value="India" <%= emp != null && "India".equals(emp.getCountry()) ? "selected" : "" %>>India</option>
                    <option value="USA" <%= emp != null && "USA".equals(emp.getCountry()) ? "selected" : "" %>>USA</option>
                    <option value="UK" <%= emp != null && "UK".equals(emp.getCountry()) ? "selected" : "" %>>UK</option>
                    <option value="Canada" <%= emp != null && "Canada".equals(emp.getCountry()) ? "selected" : "" %>>Canada</option>
                </select>
            </div>
            <div class="form-group col-md-6">
                <label>State: <span style="color: red;">*</span></label>
                <select class="form-control" name="state" id="state"
                        <%= "View".equals(selectedMode) ? "disabled" : "required" %>>
                    <option value="">Select State</option>
                    <!-- States will be populated dynamically by JavaScript -->
                </select>
            </div>
        </div>
        
        
        
        
        <div class="form-group">
    <label>Pincode: <span style="color: red;">*</span></label>
    <input type="text" class="form-control" name="pincode"
           value="<%= emp != null ? emp.getPincode() : "" %>"
           <%= "View".equals(selectedMode) ? "readonly" : "required" %>>
</div>






<div class="form-group">
    <label>Gender: <span style="color: red;">*</span></label>
    <select class="form-control" name="gender" <%= "View".equals(selectedMode) ? "disabled" : "required" %>>
        <option value="">--Select--</option>
        <option value="Male" <%= emp != null && "Male".equals(emp.getGender()) ? "selected" : "" %>>Male</option>
        <option value="Female" <%= emp != null && "Female".equals(emp.getGender()) ? "selected" : "" %>>Female</option>
        <option value="Other" <%= emp != null && "Other".equals(emp.getGender()) ? "selected" : "" %>>Other</option>
    </select>
</div>

<div class="form-group">
    <label>Pincode: <span style="color: red;">*</span></label>
    <input type="text" class="form-control" name="pincode"
           value="<%= emp != null ? emp.getPincode() : "" %>"
           <%= "View".equals(selectedMode) ? "readonly" : "required" %>>
</div>






        
        

        <!-- Other fields (Email, Emergency Contact, etc.) -->
        <div class="form-group">
            <label>Email: <span style="color: red;">*</span></label>
            <input type="email" class="form-control" name="email"
                   value="<%= emp != null ? emp.getEmail() : "" %>"
                   <%= "View".equals(selectedMode) ? "readonly" : "required" %>>
        </div>

        <div class="form-group">
            <label>Emergency Contact:</label>
            <input type="text" class="form-control" name="emergencyContact"
                   value="<%= emp != null ? emp.getEmergencyContact() : "" %>"
                   <%= "View".equals(selectedMode) ? "readonly" : "" %>>
        </div>
        
        
        <!-- new added -->
        
        
        <!-- Professional Details -->
        <h5 class="mb-3 mt-4 text-secondary border-bottom pb-2">Professional Information</h5>
        <div class="form-row">
            <div class="form-group col-md-6">
                <label>Education:</label>
                <input type="text" class="form-control" name="educationQualification"
                       value="<%= emp != null ? emp.getEducationQualification() : "" %>"
                       <%= "View".equals(selectedMode) ? "readonly" : "" %>>
            </div>
            <div class="form-group col-md-6">
                <label>Department:</label>
                <select class="form-control" name="department" <%= "View".equals(selectedMode) ? "disabled" : "" %>>
                    <option <%= emp != null && "Accounts".equals(emp.getDepartment()) ? "selected" : "" %>>Accounts</option>
                    <option <%= emp != null && "Finance".equals(emp.getDepartment()) ? "selected" : "" %>>Finance</option>
                    <option <%= emp != null && "Sales".equals(emp.getDepartment()) ? "selected" : "" %>>Sales</option>
                    <option <%= emp != null && "Software".equals(emp.getDepartment()) ? "selected" : "" %>>Software</option>
                </select>
            </div>
        </div>

        <div class="form-group">
            <label>Designation:</label>
            <input type="text" class="form-control" name="designation"
                   value="<%= emp != null ? emp.getDesignation() : "" %>"
                   <%= "View".equals(selectedMode) ? "readonly" : "" %>>
        </div>

 
 
 
 
 <!-- Professional Details -->
<h5 class="mb-3 mt-4 text-secondary border-bottom pb-2">Professional Information</h5>

<div class="form-row">
    <div class="form-group col-md-6">
        <label>Higher Education:</label>
        <select class="form-control" name="higherEducation" <%= "View".equals(selectedMode) ? "disabled" : "" %>>
            <option value="">--Select--</option>
            <option value="PUC" <%= emp != null && "PUC".equals(emp.getHigherEducation()) ? "selected" : "" %>>PUC</option>
            <option value="Diploma" <%= emp != null && "Diploma".equals(emp.getHigherEducation()) ? "selected" : "" %>>Diploma</option>
            <option value="MCA" <%= emp != null && "MCA".equals(emp.getHigherEducation()) ? "selected" : "" %>>Degree - MCA</option>
            <option value="MBA" <%= emp != null && "MBA".equals(emp.getHigherEducation()) ? "selected" : "" %>>Degree - MBA</option>
            <option value="BE" <%= emp != null && "BE".equals(emp.getHigherEducation()) ? "selected" : "" %>>Degree - BE</option>
        </select>
    </div>
    <div class="form-group col-md-6">
        <label>Department:</label>
        <select class="form-control" name="department" <%= "View".equals(selectedMode) ? "disabled" : "" %>>
            <option <%= emp != null && "Accounts".equals(emp.getDepartment()) ? "selected" : "" %>>Accounts</option>
            <option <%= emp != null && "Finance".equals(emp.getDepartment()) ? "selected" : "" %>>Finance</option>
            <option <%= emp != null && "Sales".equals(emp.getDepartment()) ? "selected" : "" %>>Sales</option>
            <option <%= emp != null && "Software".equals(emp.getDepartment()) ? "selected" : "" %>>Software</option>
        </select>
    </div>
</div>

<div class="form-group">
    <label>Designation:</label>
    <input type="text" class="form-control" name="designation"
           value="<%= emp != null ? emp.getDesignation() : "" %>"
           <%= "View".equals(selectedMode) ? "readonly" : "" %>>
</div>

<div class="form-row">
    <div class="form-group col-md-6">
        <label>Specialization:</label>
        <input type="text" class="form-control" name="specialization"
               value="<%= emp != null ? emp.getSpecialization() : "" %>"
               <%= "View".equals(selectedMode) ? "readonly" : "" %>>
    </div>
    <div class="form-group col-md-6">
        <label>Previous Employment - From:</label>
        <input type="date" class="form-control" name="prevEmpFromDate"
               value="<%= emp != null ? emp.getPrevEmpFromDate() : "" %>"
               <%= "View".equals(selectedMode) ? "readonly" : "" %>>
    </div>
</div>

<div class="form-group">
    <label>Previous Employment - To:</label>
    <input type="date" class="form-control" name="prevEmpToDate"
           value="<%= emp != null ? emp.getPrevEmpToDate() : "" %>"
           <%= "View".equals(selectedMode) ? "readonly" : "" %>>
</div>

<div class="form-row">
    <div class="form-group col-md-6">
        <label>Reference Name:</label>
        <input type="text" class="form-control" name="referenceName"
               value="<%= emp != null ? emp.getReferenceName() : "" %>"
               <%= "View".equals(selectedMode) ? "readonly" : "" %>>
    </div>
    <div class="form-group col-md-6">
        <label>Reference Contact No.:</label>
        <input type="text" class="form-control" name="referenceContact"
               value="<%= emp != null ? emp.getReferenceContact() : "" %>"
               <%= "View".equals(selectedMode) ? "readonly" : "" %>>
    </div>
</div>
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
 
        <!-- Exit Details -->
        <h5 class="mb-3 mt-4 text-secondary border-bottom pb-2">Exit Information (If Applicable)</h5>
        <div class="form-row">
            <div class="form-group col-md-6">
                <label>Date of Resign:</label>
                <input type="date" class="form-control" name="dateOfResign"
                       value="<%= emp != null && emp.getDateOfResign() != null ? emp.getDateOfResign() : "" %>"
                       <%= "View".equals(selectedMode) ? "readonly" : "" %>>
            </div>
            <div class="form-group col-md-6">
                <label>Relieving Date:</label>
                <input type="date" class="form-control" name="relievingDate"
                       value="<%= emp != null && emp.getRelievingDate() != null ? emp.getRelievingDate() : "" %>"
                       <%= "View".equals(selectedMode) ? "readonly" : "" %>>
            </div>
        </div>

        <div class="form-group">
            <label>Next Company:</label>
            <input type="text" class="form-control" name="nextCompany"
                   value="<%= emp != null ? emp.getNextCompany() : "" %>"
                   <%= "View".equals(selectedMode) ? "readonly" : "" %>>
        </div>

        
        
        
        
        <div class="form-group text-center mt-4">
    <input type="submit" value="Save" class="btn btn-success mx-2" <%= "View".equals(selectedMode) ? "disabled" : "" %>>
    <input type="reset" value="Cancel" class="btn btn-warning mx-2" <%= "View".equals(selectedMode) ? "disabled" : "" %>>
    <button type="button" class="btn btn-danger mx-2" onclick="window.location.href='index.jsp'">Exit</button>
</div>
        
         
    </form>
         --%>
     
     
     
     <!-- Personal Details -->
<h5 class="mb-3 text-secondary border-bottom pb-2">Personal Information</h5>
<div class="form-row">
   <div class="form-group col-md-6">
    <label>Emp Code: <span style="color: red;">*</span></label>
    <input type="text" class="form-control" name="empCode"
           value="<%= emp != null ? emp.getEmpCode() : "" %>"
           <%= "View".equals(selectedMode) ? "readonly" : "required" %>
           maxlength="6" minlength="6" pattern="^[A-Za-z0-9]{6}$" 
           title="Employee Code must be exactly 7 characters long and contain only letters and numbers.">
</div>


    <div class="form-group col-md-6">
        <label>Emp Name: <span style="color: red;">*</span></label>
        <input type="text" class="form-control" name="empName"
               value="<%= emp != null ? emp.getEmpName() : "" %>"
               <%= "View".equals(selectedMode) ? "readonly" : "required" %>>
    </div>
</div>

<div class="form-row">
    <div class="form-group col-md-6">
        <label>DOB: <span style="color: red;">*</span></label>
        <input type="date" class="form-control" name="dob"
               value="<%= emp != null && emp.getDob() != null ? emp.getDob() : "" %>"
               <%= "View".equals(selectedMode) ? "readonly" : "required" %>>
    </div>
    
    <%-- <div class="form-group col-md-6">
        <label>Contact No: <span style="color: red;">*</span></label>
        <input type="text" class="form-control" name="contactNo"
               value="<%= emp != null ? emp.getContactNo() : "" %>"
               <%= "View".equals(selectedMode) ? "readonly" : "required" %>>
    </div> --%>
    
    
   <div class="form-group col-md-6">
    <label>Contact No: <span style="color: red;">*</span></label>
    <input type="text" class="form-control" name="contactNo"
           pattern="\d{10}" maxlength="10" minlength="10"
           inputmode="numeric"
           title="Enter exactly 10 digits"
           value="<%= emp != null ? emp.getContactNo() : "" %>"
           <%= "View".equals(selectedMode) ? "readonly" : "required" %>>
</div>

</div>

<div class="form-row">
    <div class="form-group col-md-6">
        <label>Gender: <span style="color: red;">*</span></label>
        <select class="form-control" name="gender" <%= "View".equals(selectedMode) ? "disabled" : "required" %>>
            <option value="">--Select--</option>
            <option value="Male" <%= emp != null && "Male".equals(emp.getGender()) ? "selected" : "" %>>Male</option>
            <option value="Female" <%= emp != null && "Female".equals(emp.getGender()) ? "selected" : "" %>>Female</option>
            <option value="Other" <%= emp != null && "Other".equals(emp.getGender()) ? "selected" : "" %>>Other</option>
        </select>
    </div>

    <div class="form-group col-md-6">
        <label>Address:<span style="color:red;">*</span></label>
        <input type="text" class="form-control" name="address"
               value="<%= emp != null ? emp.getAddress() : "" %>"
               <%= "View".equals(selectedMode) ? "readonly" : "required" %>>
    </div>
</div>


<div class="form-row">
    <div class="form-group col-md-6">
        <label>Country: <span style="color: red;">*</span></label>
        <select class="form-control" name="country" id="country"
                <%= "View".equals(selectedMode) ? "disabled" : "required" %>
                onchange="updateStates()">
            <option value="">Select Country</option>
            <option value="India" <%= emp != null && "India".equals(emp.getCountry()) ? "selected" : "" %>>India</option>
            <option value="USA" <%= emp != null && "USA".equals(emp.getCountry()) ? "selected" : "" %>>USA</option>
            <option value="UK" <%= emp != null && "UK".equals(emp.getCountry()) ? "selected" : "" %>>UK</option>
            <option value="Canada" <%= emp != null && "Canada".equals(emp.getCountry()) ? "selected" : "" %>>Canada</option>
        </select>
    </div>
    <div class="form-group col-md-6">
        <label>State: <span style="color: red;">*</span></label>
        <select class="form-control" name="state" id="state"
                <%= "View".equals(selectedMode) ? "disabled" : "required" %>>
            <option value="">Select State</option>
            <!-- States will be populated dynamically by JavaScript -->
        </select>
    </div>
</div>
<div class="form-row">
<div class="form-group col-md-6">
    <label>Pincode: <span style="color: red;">*</span></label>
    <input type="text" class="form-control" name="pincode"
           pattern="\d{6}" maxlength="6" minlength="6"
           inputmode="numeric"
           title="Enter exactly 6 digits"
           value="<%= emp != null ? emp.getPincode() : "" %>"
           <%= "View".equals(selectedMode) ? "readonly" : "required" %>>
</div>


<!-- Other fields (Email, Emergency Contact, etc.) -->
<div class="form-group col-md-6">
    <label>Email: <span style="color: red;">*</span></label>
    <input type="email" class="form-control" name="email"
           value="<%= emp != null ? emp.getEmail() : "" %>"
           <%= "View".equals(selectedMode) ? "readonly" : "required" %>>
</div>
</div>
<div class="form-row">
<div class="form-group col-md-6">
    <label>Emergency Contact: <span style="color: red;">*</span></label>
    <input type="text" class="form-control" name="emergencyContact"
           pattern="\d{10}" maxlength="10" minlength="10"
           inputmode="numeric"
           title="Enter exactly 10 digits"
           value="<%= emp != null ? emp.getEmergencyContact() : "" %>"
           <%= "View".equals(selectedMode) ? "readonly" : "required" %>>
</div>














</div>

<%-- <!-- Professional Details -->
<h5 class="mb-3 mt-4 text-secondary border-bottom pb-2">Professional Information</h5>

<div class="form-row">
    <div class="form-group col-md-6">
        <label>Higher Education:</label>
        <select class="form-control" name="higherEducation" <%= "View".equals(selectedMode) ? "disabled" : "" %>>
            <option value="">--Select--</option>
            <option value="PUC" <%= emp != null && "PUC".equals(emp.getHigherEducation()) ? "selected" : "" %>>PUC</option>
            <option value="Diploma" <%= emp != null && "Diploma".equals(emp.getHigherEducation()) ? "selected" : "" %>>Diploma</option>
            <option value="MCA" <%= emp != null && "MCA".equals(emp.getHigherEducation()) ? "selected" : "" %>>Degree - MCA</option>
            <option value="MBA" <%= emp != null && "MBA".equals(emp.getHigherEducation()) ? "selected" : "" %>>Degree - MBA</option>
            <option value="BE" <%= emp != null && "BE".equals(emp.getHigherEducation()) ? "selected" : "" %>>Degree - BE</option>
        </select>
    </div>
    <div class="form-group col-md-6">
        <label>Department:</label>
        <select class="form-control" name="department" <%= "View".equals(selectedMode) ? "disabled" : "" %>>
            <option <%= emp != null && "Accounts".equals(emp.getDepartment()) ? "selected" : "" %>>Accounts</option>
            <option <%= emp != null && "Finance".equals(emp.getDepartment()) ? "selected" : "" %>>Finance</option>
            <option <%= emp != null && "Sales".equals(emp.getDepartment()) ? "selected" : "" %>>Sales</option>
            <option <%= emp != null && "Software".equals(emp.getDepartment()) ? "selected" : "" %>>Software</option>
        </select>
    </div>
</div>

<div class="form-group">
    <label>Designation:</label>
    <input type="text" class="form-control" name="designation"
           value="<%= emp != null ? emp.getDesignation() : "" %>"
           <%= "View".equals(selectedMode) ? "readonly" : "" %>>
</div>

<div class="form-row">
    <div class="form-group col-md-6">
        <label>Specialization:</label>
        <input type="text" class="form-control" name="specialization"
               value="<%= emp != null ? emp.getSpecialization() : "" %>"
               <%= "View".equals(selectedMode) ? "readonly" : "" %>>
    </div> --%>
    
    
    
    
    
    
    <!-- Professional Details -->
<h5 class="mb-3 mt-4 text-secondary border-bottom pb-2">Professional Information</h5>

<div class="form-row">
    <div class="form-group col-md-6">
        <label>Higher Education:</label>
        <select class="form-control" name="higherEducation" <%= "View".equals(selectedMode) ? "disabled" : "" %>>
            <option value="">--Select--</option>
            <option value="PUC" <%= emp != null && "PUC".equals(emp.getHigherEducation()) ? "selected" : "" %>>PUC</option>
            <option value="Diploma" <%= emp != null && "Diploma".equals(emp.getHigherEducation()) ? "selected" : "" %>>Diploma</option>
            <option value="MCA" <%= emp != null && "MCA".equals(emp.getHigherEducation()) ? "selected" : "" %>>Degree - MCA</option>
            <option value="MBA" <%= emp != null && "MBA".equals(emp.getHigherEducation()) ? "selected" : "" %>>Degree - MBA</option>
            <option value="BE" <%= emp != null && "BE".equals(emp.getHigherEducation()) ? "selected" : "" %>>Degree - BE</option>
        </select>
    </div>
    <div class="form-group col-md-6">
        <label>Specialization:</label>
        <input type="text" class="form-control" name="specialization"
               value="<%= emp != null ? emp.getSpecialization() : "" %>"
               <%= "View".equals(selectedMode) ? "readonly" : "" %>>
    </div>
</div>

<div class="form-row">
    <div class="form-group col-md-6">
        <label>Department:</label>
        <select class="form-control" name="department" <%= "View".equals(selectedMode) ? "disabled" : "" %>>
            <option <%= emp != null && "Accounts".equals(emp.getDepartment()) ? "selected" : "" %>>Accounts</option>
            <option <%= emp != null && "Finance".equals(emp.getDepartment()) ? "selected" : "" %>>Finance</option>
            <option <%= emp != null && "Sales".equals(emp.getDepartment()) ? "selected" : "" %>>Sales</option>
            <option <%= emp != null && "Software".equals(emp.getDepartment()) ? "selected" : "" %>>Software</option>
        </select>
    </div>
    <div class="form-group col-md-6">
        <label>Designation:</label>
        <input type="text" class="form-control" name="designation"
               value="<%= emp != null ? emp.getDesignation() : "" %>"
               <%= "View".equals(selectedMode) ? "readonly" : "" %>>
    </div>
</div>
    
  <div class="form-row">
    <div class="form-group col-md-6">
        <label>Previous Employment - From:</label>
        <input type="date" class="form-control" name="prevEmpFromDate"
               value="<%= emp != null ? emp.getPrevEmpFromDate() : "" %>"
               <%= "View".equals(selectedMode) ? "readonly" : "" %>>
    </div>
    <div class="form-group col-md-6">
        <label>Previous Employment - To:</label>
        <input type="date" class="form-control" name="prevEmpToDate"
               value="<%= emp != null ? emp.getPrevEmpToDate() : "" %>"
               <%= "View".equals(selectedMode) ? "readonly" : "" %>>
    </div>


</div>

<div class="form-row">
    <div class="form-group col-md-6">
        <label>Reference Name:</label>
        <input type="text" class="form-control" name="referenceName"
               value="<%= emp != null ? emp.getReferenceName() : "" %>"
               <%= "View".equals(selectedMode) ? "readonly" : "" %>>
    </div>
    
    
    
    
    <div class="form-group col-md-6">
    <label>Reference Contact No.:</label>
    <input type="text" class="form-control" name="referenceContact"
           pattern="\d{10}" maxlength="10" minlength="10"
           inputmode="numeric"
           title="Enter exactly 10 digits"
           value="<%= emp != null ? emp.getReferenceContact() : "" %>"
           <%= "View".equals(selectedMode) ? "readonly" : "" %>>
</div>

    
    
    
    
    

</div>

<!-- Exit Details -->
<h5 class="mb-3 mt-4 text-secondary border-bottom pb-2">Exit Information (If Applicable)</h5>
<div class="form-row">
    <div class="form-group col-md-6">
        <label>Date of Resign:</label>
        <input type="date" class="form-control" name="dateOfResign"
               value="<%= emp != null && emp.getDateOfResign() != null ? emp.getDateOfResign() : "" %>"
               <%= "View".equals(selectedMode) ? "readonly" : "" %>>
    </div>
    <div class="form-group col-md-6">
        <label>Relieving Date:</label>
        <input type="date" class="form-control" name="relievingDate"
               value="<%= emp != null && emp.getRelievingDate() != null ? emp.getRelievingDate() : "" %>"
               <%= "View".equals(selectedMode) ? "readonly" : "" %>>
    </div>
    </div>
<div class="form-row">
<div class="form-group col-md-6 ">
    <label>Next Company:</label>
    <input type="text" class="form-control" name="nextCompany"
           value="<%= emp != null ? emp.getNextCompany() : "" %>"
           <%= "View".equals(selectedMode) ? "readonly" : "" %>>

</div>

</div>





<div class="form-group text-center mt-4">
    <input type="submit" value="Save" class="btn btn-success mx-2" <%= "View".equals(selectedMode) ? "disabled" : "" %>>
    <input type="reset" value="Cancel" class="btn btn-warning mx-2" <%= "View".equals(selectedMode) ? "disabled" : "" %>>
    <button type="button" class="btn btn-danger mx-2" onclick="window.location.href='index.jsp'">Exit</button>
</div>


     </form>   
        

</body>
</html>

    
