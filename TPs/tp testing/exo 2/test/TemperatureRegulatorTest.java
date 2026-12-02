
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TemperatureRegulatorTest {

    @Test
    public void compute_belowLowerBoundary_shouldReturnHeat() {
        TemperatureRegulator regulator = new TemperatureRegulator();
        assertEquals(TemperatureRegulator.Action.HEAT, regulator.compute(19.4, 20.0));
    }

    @Test
    public void compute_onLowerBoundary_shouldReturnStandby() {
        TemperatureRegulator regulator = new TemperatureRegulator();
        assertEquals(TemperatureRegulator.Action.STANDBY, regulator.compute(19.5, 20.0));
    }

    @Test
    public void compute_justAboveLowerBoundary_shouldReturnStandby() {
        TemperatureRegulator regulator = new TemperatureRegulator();
        assertEquals(TemperatureRegulator.Action.STANDBY, regulator.compute(19.6, 20.0));
    }

    @Test
    public void compute_atTarget_shouldReturnStandby() {
        TemperatureRegulator regulator = new TemperatureRegulator();
        assertEquals(TemperatureRegulator.Action.STANDBY, regulator.compute(20.0, 20.0));
    }

    @Test
    public void compute_justBelowUpperBoundary_shouldReturnStandby() {
        TemperatureRegulator regulator = new TemperatureRegulator();
        assertEquals(TemperatureRegulator.Action.STANDBY, regulator.compute(20.4, 20.0));
    }

    @Test
    public void compute_onUpperBoundary_shouldReturnStandby() {
        TemperatureRegulator regulator = new TemperatureRegulator();
        assertEquals(TemperatureRegulator.Action.STANDBY, regulator.compute(20.5, 20.0));
    }

    @Test
    public void compute_aboveUpperBoundary_shouldReturnCool() {
        TemperatureRegulator regulator = new TemperatureRegulator();
        assertEquals(TemperatureRegulator.Action.COOL, regulator.compute(20.6, 20.0));
    }

    @Test
    public void compute_floatingPointBoundary_shouldReturnStandby() {
        // 20.7 - 20.2 is mathematically 0.5, which should be STANDBY
        TemperatureRegulator regulator = new TemperatureRegulator();
        assertEquals(TemperatureRegulator.Action.STANDBY, regulator.compute(20.7, 20.2));
    }
}
