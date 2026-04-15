package src.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Vehicle {
    //usando siempre el sistema internacional
    private double mass; //en kg
    private double speed; //en m/s
    private double rpm; //en rpm
    private int gear;
    private double throttle; //de 0.0 a 1.0
}
