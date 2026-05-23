package ua.khpi.oop.lab06.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ScenarioPolymorphismTest {

    @Test
    void shouldDispatchToConcreteImplementations() {
        AutomationScenario[] scenarios = {
                new LightingScenario("L-01", "Test Light", true, 50),
                new ClimateScenario("C-01", "Test Climate", true, 22)
        };

        String[] actual = new String[scenarios.length];
        for (int i = 0; i < scenarios.length; i++) {
            actual[i] = scenarios[i].executeScenario("MOTION_AND_TEMP_CHANGE");
        }

        assertEquals("Lighting activated at 50% brightness.", actual[0]);
        assertEquals("Climate adjusted to 22°C.", actual[1]);
    }
}