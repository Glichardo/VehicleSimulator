package src.simulation;


import lombok.AllArgsConstructor;
import src.engine.Engine;
import src.engine.Transmission;
import src.model.Vehicle;
import src.physic.Physics;

@AllArgsConstructor
public class SimulationService {

    private final Engine engine;
    private final Transmission transmission;
    private final Physics physics;

    private final double wheelRadius = 0.3;

    public void update(Vehicle car, double dt) {

        double torque = engine.getTorque(car.getRpm(), car.getThrottle());

        double wheelTorque = transmission.getWheelTorque(torque, car.getGear());
        double force = wheelTorque / wheelRadius;

        double air = physics.calculateAirDrag(car.getSpeed());
        double rolling = physics.calculateRollingResistance(car.getMass());
        double resistance = air + rolling;

        double acceleration = physics.calculateAcceleration(force, resistance, car.getMass());

        car.setSpeed(car.getSpeed() + acceleration * dt);

        //rpms
        double totalRatio = transmission.getTotalRatio(car.getGear());

        //rpms de las ruedas
        double rpmFromWheels = (car.getSpeed() / wheelRadius) * totalRatio;

        //acelerador (motor puede subir rpm)
        double rpmFromEngine = car.getThrottle() * 3000;

        double targetRpm = rpmFromWheels + rpmFromEngine;

        // Evitar que baje de ralentí
        car.setRpm(Math.max(targetRpm, 750));
    }
}
