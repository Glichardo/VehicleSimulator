package src.engine;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Engine {

    private final double[][] torqueCurve = {
            {1000, 100}, //rpm, n/m
            {1500, 160},
            {2000, 280},
            {2500, 320},
            {3000, 340},
            {3500, 330},
            {4000, 325},
            {4500, 170}
    };

    public double getTorque(double rpm, double throttle) {
        double baseTorque = interpolateTorque(rpm);
        return baseTorque * throttle;
    }

    private double interpolateTorque(double rpm) {
        for (int i = 0; i < torqueCurve.length - 1; i++) {
            double[] p1 = torqueCurve[i];
            double[] p2 = torqueCurve[i + 1];

            if (rpm >= p1[0] && rpm <= p2[0]) {
                double t = (rpm - p1[0]) / (p2[0] - p1[0]);
                return p1[1] + t * (p2[1] - p1[1]);
            }
        }
        return torqueCurve[torqueCurve.length - 1][1];
    }
}
