package src;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.log4j.Log4j;
import src.engine.Engine;
import src.physic.Physics;
import src.engine.Transmission;
import src.model.Vehicle;
import src.simulation.SimulationService;

import java.util.Scanner;

@Data
@AllArgsConstructor
@Log4j
public class Main {

    public static void main(String[] args) throws InterruptedException {

        Vehicle car = new Vehicle();
        car.setMass(1300);
        car.setGear(1);
        car.setThrottle(0.5);
        car.setRpm(1000);

        SimulationService sim = new SimulationService(
                new Engine(),
                new Transmission(),
                new Physics()
        );

        double dt = 0.05;

        for (int i = 0; i < 200; i++) {

            sim.update(car, dt);

            log.info(String.format(
                    "t=%.2fs | v=%.2f m/s | rpm=%.2f | throttle=%.2f",
                    i * dt,
                    car.getSpeed(),
                    car.getRpm(),
                    car.getThrottle()
            ));

            //para que no sea superrápido
            Thread.sleep(50);
        }
    }
}
