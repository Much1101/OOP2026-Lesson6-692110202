package com.campus.hr.app;

import com.campus.hr.intern.Intern;
import com.campus.hr.model.Employee;
import com.campus.hr.model.FullTimeEmployee;
import com.campus.hr.model.PartTimeEmployee;
import com.campus.hr.model.Payroll;

public class Main {
    public static void main(String[] args) {
        Payroll p = new Payroll();
        p.hire(new FullTimeEmployee("E01", "Somchai", 30000, 5000));
        p.hire(new PartTimeEmployee("E02", "Suda", 80, 150));
        p.hire(new Intern("E03", "Krit", 9000, 20));
        p.printAll();

        System.out.println("Staff: " + p.getCount());
        System.out.println("Total pay: " + p.totalPay());

        Employee x = new FullTimeEmployee("E04", "Nida", 20000, 1000);
        System.out.println("Upcast: " + x.getRole() + " " + x.monthlyPay());
    }
}