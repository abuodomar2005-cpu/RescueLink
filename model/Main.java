package model;

import Ui.MainMenu;
import services.RescueService;

public class Main {
    public static void main(String[] args) {
        ReliefCenter[] centers = {
                new ReliefCenter("C01", "North Center", "North Area", 500),
                new ReliefCenter("C02", "South Center", "South Area", 400),
                new ReliefCenter("C03", "Central Center", "Central Area", 800)
        };
        String[] defaults = {"Food", "Water", "Medical", "Shelter", "Clothing"};
        RescueService service = new RescueService(defaults, centers);
//        // بيانات تجريبية
//        service.registerBeneficiary(new Beneficiary(1001, "Ahmed Ali", "North Area", "0599123456", 5));
//        service.registerBeneficiary(new Beneficiary(1002, "Sara Hassan", "South Area", "0598765432", 3));
//        service.registerBeneficiary(new Beneficiary(1003, "Omar Khaled", "Central Area", "0597654321", 4));
//
//        service.addSupply("Water", 500);
//        service.addSupply("Food", 300);
//        service.addSupply("Medicine", 100);
//
//        service.registerVolunteer(new Volunteer(301, "Lina Said", "C01"));
//        service.registerVolunteer(new Volunteer(302, "Khaled Omar", "C02"));
//        service.registerVolunteer(new Volunteer(303, "Huda Nasser", "C03"));

        new MainMenu(service).start();
    }
}