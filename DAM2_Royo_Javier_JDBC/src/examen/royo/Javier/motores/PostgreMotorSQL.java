package examen.royo.Javier.motores;

import java.sql.DriverManager;

public class PostgreMotorSQL extends MotorSQL {
    private static final String URL =
            "jdbc:postgresql://royojavier-dam.cu3hr8am47yj.us-east-1.rds.amazonaws.com:5432/tu_base_de_datos";
    private static final String USER = "postgres";
    private static final String PASSWORD = "A123456b";
    private static final String DRIVER = "org.postgresql.Driver";

    public PostgreMotorSQL() {
        super(URL, USER, PASSWORD, DRIVER);
    }

    @Override
    public void connect() {
        try {
            Class.forName(driver);
            conn = DriverManager.getConnection(url, user, password);
            System.out.println("CONEXIÓN OK");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
