package ua.khpi.oop.lab06.model;

public abstract class AutomationScenario {
    protected final String scenarioId;
    protected final String name;
    protected boolean isActive;

    protected AutomationScenario(String scenarioId, String name, boolean isActive) {
        this.scenarioId = scenarioId;
        this.name = name;
        this.isActive = isActive;
    }

    public String summary() {
        return scenarioId + " [" + name + "], active=" + isActive;
    }

    public void deactivate() {
        this.isActive = false;
    }

    // Абстрактний метод, що визначає спільний контракт
    public abstract String executeScenario(String triggerContext);
}