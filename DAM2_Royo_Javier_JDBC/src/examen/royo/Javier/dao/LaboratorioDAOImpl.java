package examen.royo.Javier.dao;

public class LaboratorioDAOImpl {
    private static final String SQL_INSERT =
            "INSERT INTO LABORATORIO " +
                    "(NOMBRE, PAIS) " +
                    "VALUES (?, ?)";
    private static final String SQL_UPDATE =
            "UPDATE SATELITES SET " +
                    "NOMBRE=?, PAIS=? " +
                    "WHERE ID=?";
    private static final String SQL_DELETE =
            "DELETE FROM LABORATORIO WHERE ID=?";

    private  static final String SQL_FIND =
            "SELECT * FROM LABORATORIO WHERE ID=?";
}
