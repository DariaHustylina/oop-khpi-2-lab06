package ua.khpi.oop.lab06.demo;

import ua.khpi.oop.lab06.model.AutomationScenario;
import ua.khpi.oop.lab06.model.ClimateScenario;
import ua.khpi.oop.lab06.model.LightingScenario;
import ua.khpi.oop.lab06.model.SecurityScenario;

public class Main {
    public static void main(String[] args) {
        AutomationScenario[] scenarios = {
                new LightingScenario("L-01", "Evening Lights", true, 75),
                new ClimateScenario("C-01", "Night Cooling", true, 19),
                new SecurityScenario("S-01", "Perimeter Defense", true, "MAXIMUM")
        };

        String triggerEvent = "BREACH_AND_MOTION_DETECTED";
        System.out.println("Processing event: " + triggerEvent + "\n");

        for (AutomationScenario scenario : scenarios) {
            System.out.println(scenario.summary());
            System.out.println("Result: " + scenario.executeScenario(triggerEvent));
            System.out.println("--------------------------------------------------");
        }
    }
}