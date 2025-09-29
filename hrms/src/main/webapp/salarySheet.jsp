<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, java.text.*" %>
<%
    class Employee {
        String name, doj, dob, uan, esic;
        double age, gross, pfEE, pfER, esicEE, esicER, pt, totalDeduction;

        Employee(String name, String doj, String dob, double age, String uan, String esic,
                 double gross, double pfEE, double pfER, double esicEE, double esicER, double pt) {
            this.name = name;
            this.doj = doj;
            this.dob = dob;
            this.age = age;
            this.uan = uan;
            this.esic = esic;
            this.gross = gross;
            this.pfEE = pfEE;
            this.pfER = pfER;
            this.esicEE = esicEE;
            this.esicER = esicER;
            this.pt = pt;
            this.totalDeduction = pfEE + esicEE + pt;
        }
    }

    List<Employee> employees = new ArrayList<>();
    employees.add(new Employee("Kavya Samani", "01/08/2023", "17/01/2002", 23.30, "101981231262", "7700576532", 13754, 600, 600, 448, 104, 0));
    employees.add(new Employee("Chaithra M", "01/08/2023", "19/12/2001", 23.38, "101981226202", "7700576531", 19000, 600, 600, 618, 143, 0));
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Salary Sheet - March 2025</title>
    <style>
        body { font-family: Arial, sans-serif; padding: 20px; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        th, td { border: 1px solid #ccc; padding: 8px; text-align: center; }
        th { background-color: #f0f0f0; }
        .highlight { background-color: #ffff99; }
    </style>
</head>
<body>
    <h2>Salary Sheet - March 2025</h2>
    <table>
        <thead>
            <tr>
                <th>Name</th>
                <th>Date of Joining</th>
                <th>DOB</th>
                <th>Age</th>
                <th>UAN</th>
                <th>ESIC</th>
                <th class="highlight">Gross Salary</th>
                <th>PF EE</th>
                <th>PF ER</th>
                <th>ESIC EE</th>
                <th>ESIC ER</th>
                <th>PT</th>
                <th>Total Deduction</th>
            </tr>
        </thead>
        <tbody>
        <%
            for(Employee emp : employees) {
        %>
            <tr>
                <td><%= emp.name %></td>
                <td><%= emp.doj %></td>
                <td><%= emp.dob %></td>
                <td><%= emp.age %></td>
                <td><%= emp.uan %></td>
                <td><%= emp.esic %></td>
                <td class="highlight"><%= emp.gross %></td>
                <td><%= emp.pfEE %></td>
                <td><%= emp.pfER %></td>
                <td><%= emp.esicEE %></td>
                <td><%= emp.esicER %></td>
                <td><%= emp.pt %></td>
                <td><%= emp.totalDeduction %></td>
            </tr>
        <%
            }
        %>
        </tbody>
    </table>
</body>
</html>
