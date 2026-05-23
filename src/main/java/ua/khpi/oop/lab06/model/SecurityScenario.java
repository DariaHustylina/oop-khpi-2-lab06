package ua.khpi.oop.lab06.model;

public class SecurityScenario extends AutomationScenario {
    private final String securityLevel;

    public SecurityScenario(String scenarioId, String name, boolean isActive, String securityLevel) {
        super(scenarioId, name, isActive);
        this.securityLevel = securityLevel;
    }

    @Override
    public String executeScenario(String triggerContext) {
        if (!isActive) {
            return "Security scenario denied: inactive";
        }
        return triggerContext.contains("BREACH")
                ? "SECURITY ALERT: Initiating " + securityLevel + " protocols!"
                : "Security status normal.";
    }
}