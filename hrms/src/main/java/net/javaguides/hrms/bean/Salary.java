package net.javaguides.hrms.bean;

public class Salary {
    private String empCode;
    private String month;
    private String year;
    private double salary;
    private double paidDays;
    private double pfSal;
    private double esiSal;
    private double pt;
    private double grossSalary;
    private double pfEe;
    private double pfEr;
    private double esicEe;
    private double esicEr;
    private double deduction;
    private double netSalary;
    private String status;

    // Getters and Setters
    public String getEmpCode() { return empCode; }
    public void setEmpCode(String empCode) { this.empCode = empCode; }

    public String getMonth() { return month; }
    public void setMonth(String month) { this.month = month; }

    public String getYear() { return year; }
    public void setYear(String year) { this.year = year; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public double getPaidDays() { return paidDays; }
    public void setPaidDays(double paidDays) { this.paidDays = paidDays; }

    public double getPfSal() { return pfSal; }
    public void setPfSal(double pfSal) { this.pfSal = pfSal; }

    public double getEsiSal() { return esiSal; }
    public void setEsiSal(double esiSal) { this.esiSal = esiSal; }

    public double getPt() { return pt; }
    public void setPt(double pt) { this.pt = pt; }

    public double getGrossSalary() { return grossSalary; }
    public void setGrossSalary(double grossSalary) { this.grossSalary = grossSalary; }

    public double getPfEe() { return pfEe; }
    public void setPfEe(double pfEe) { this.pfEe = pfEe; }

    public double getPfEr() { return pfEr; }
    public void setPfEr(double pfEr) { this.pfEr = pfEr; }

    public double getEsicEe() { return esicEe; }
    public void setEsicEe(double esicEe) { this.esicEe = esicEe; }

    public double getEsicEr() { return esicEr; }
    public void setEsicEr(double esicEr) { this.esicEr = esicEr; }

    public double getDeduction() { return deduction; }
    public void setDeduction(double deduction) { this.deduction = deduction; }

    public double getNetSalary() { return netSalary; }
    public void setNetSalary(double netSalary) { this.netSalary = netSalary; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
