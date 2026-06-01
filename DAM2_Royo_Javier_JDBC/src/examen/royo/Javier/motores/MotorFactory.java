package examen.royo.Javier.motores;

public class MotorFactory {
    public static final String POSTGRE = "POSTGRE";

    public static PostgreMotorSQL create(String motor) {
        switch (motor) {
            case POSTGRE:
                return new PostgreMotorSQL();
            default:
                throw new IllegalArgumentException(
                        "Motor no soportado: " + motor);
        }
    }
}
