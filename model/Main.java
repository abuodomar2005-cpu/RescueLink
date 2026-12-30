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
        new MainMenu(service).start();
    }
}
