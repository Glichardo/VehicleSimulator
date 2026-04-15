package src.physic;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Physics {

    private static final double RHO = 1.225;
    private static final double CD = 0.30;
    private static final double AREA = 2.2;
    private static final double CR = 0.015;
    private static final double G = 9.81;

    public double calculateAirDrag(double speed) {
        return 0.5 * RHO * CD * AREA * speed * speed;
    }

    public double calculateRollingResistance(double mass) {
        return CR * mass * G;
    }

    public double calculateAcceleration(double force, double resistance, double mass) {
        return (force - resistance) / mass;
    }
}