package ua.khpi.oop.lab06.model;

public class ClimateScenario extends AutomationScenario {
    private final int targetTemperature;

    public ClimateScenario(String scenarioId, String name, boolean isActive, int targetTemperature) {
        super(scenarioId, name, isActive);
        this.targetTemperature = targetTemperature;
    }

    @Override
    public String executeScenario(String triggerContext) {
        if (!isActive) {
            return "Climate scenario denied: inactive";
        }
        return triggerContext.contains("TEMP_CHANGE")
                ? "Climate adjusted to " + targetTemperature + "°C."
                : "Climate scenario maintaining current state.";
    }
}