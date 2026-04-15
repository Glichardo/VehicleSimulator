package src.engine;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Transmission {

    private final double[] gearRatios = {0, 3.5, 2.1, 1.4, 1.0, 0.8};
    private final double finalDrive = 3.2;
    private final double efficiency = 0.9;

    public double getWheelTorque(double engineTorque, int gear) {
        return engineTorque * gearRatios[gear] * finalDrive * efficiency;
    }

    public double getTotalRatio(int gear) {
        return gearRatios[gear] * finalDrive;
    }
}
