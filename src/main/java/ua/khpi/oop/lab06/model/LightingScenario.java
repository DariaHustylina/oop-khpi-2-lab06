package ua.khpi.oop.lab06.model;

public class LightingScenario extends AutomationScenario {
    private final int targetBrightness;

    public LightingScenario(String scenarioId, String name, boolean isActive, int targetBrightness) {
        super(scenarioId, name, isActive);
        this.targetBrightness = targetBrightness;
    }

    @Override
    public String executeScenario(String triggerContext) {
        if (!isActive) {
            return "Lighting scenario denied: inactive";
        }
        return triggerContext.contains("MOTION")
                ? "Lighting activated at " + targetBrightness + "% brightness."
                : "Lighting scenario ignoring trigger: " + triggerContext;
    }
}