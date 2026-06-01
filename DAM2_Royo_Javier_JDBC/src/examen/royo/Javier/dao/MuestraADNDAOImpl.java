package examen.royo.Javier.dao;

import examen.royo.Javier.beans.MuestraADN;
import examen.royo.Javier.motores.PostgreMotorSQL;

import java.sql.ResultSet;
import java.util.ArrayList;

public class MuestraADNDAOImpl extends AbstractDAO<MuestraADN>{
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

    private static final String SQL_FIND_ALL =
            "SELECT * FROM LABORATORIOS ORDER BY ID";

    private static final String SQL_FIND_BY_LABORATORIO =
            "SELECT * FROM SATELITES WHERE AGENCIA_ID=? ORDER BY NOMBRE";



    public MuestraADNDAOImpl(PostgreMotorSQL motorSQL) {
        super(motorSQL);
    }

    @Override
    public void add(MuestraADN m) {
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_INSERT);
            motorSQL.getPs().setString(1, m.getCodigo());
            motorSQL.getPs().setString(2, m.getTipo());
            motorSQL.getPs().setString(3, m.getFechaExtraccion());
            motorSQL.getPs().setDouble(4, m.getLaboratorio().getId());
            int rows = motorSQL.executeUpdate();
            System.out.println("ADD -> filas insertadas: " + rows);
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }

    }

    @Override
    public void update(int id, MuestraADN m) {
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_INSERT);
            motorSQL.getPs().setString(1, m.getCodigo());
            motorSQL.getPs().setString(2, m.getTipo());
            motorSQL.getPs().setString(3, m.getFechaExtraccion());
            motorSQL.getPs().setDouble(4, m.getLaboratorio().getId());
            int rows = motorSQL.executeUpdate();
            System.out.println("ADD -> filas actualizadas: " + rows);
        } catch (Exception e) {
            printError(e);
        }finally {
            motorSQL.close();
        }
    }

    @Override
    public void delete(int id) {
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_DELETE);
            motorSQL.getPs().setInt(1, id);

            int rows = motorSQL.executeUpdate();
            System.out.println("DELETE → filas borradas: " + rows);

        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
    }

    @Override
    public MuestraADN find(int id) {
        MuestraADN m = null;
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_FIND);
            motorSQL.getPs().setInt(1, id);

            ResultSet rs = motorSQL.executeQuery();
            if (rs.next()) {
                m = mapMuestraADN(rs);
            }
        } catch (Exception e) {
            printError(e);
        } finally {
            motorSQL.close();
        }
        return m;
    }

    @Override
    public ArrayList<MuestraADN> findAll() {
        ArrayList<MuestraADN> lista = new ArrayList<>();
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_FIND_ALL);

            ResultSet rs = motorSQL.executeQuery();
            while (rs.next()){
                lista.add(mapMuestraADN(rs));
            }
        }catch (Exception e){
            printError(e);
        }finally {
            motorSQL.close();
        }
        return lista;
    }

    public ArrayList<MuestraADN> findByLaboratorio(int laboratorioId){
        ArrayList<MuestraADN> lista = new ArrayList<>();
        try {
            motorSQL.connect();
            motorSQL.prepare(SQL_FIND_BY_LABORATORIO);
            motorSQL.getPs().setInt(1, laboratorioId);
            ResultSet rs = motorSQL.executeQuery();
            while (rs.next()){
                lista.add(mapMuestraADN(rs));
            }
        }catch (Exception e){
            printError(e);
        }finally {
            motorSQL.close();
        }
        return lista;
    }
    private MuestraADN mapMuestraADN(ResultSet rs) throws Exception{
        MuestraADN m = new MuestraADN();
        m.setId(rs.getInt("id"));
        m.setCodigo(rs.getString("Codigo"));
        m.setTipo(rs.getString("Tipo"));
        m.setFechaExtraccion(rs.getString("fechaExtraccion"));
        return m;
    }
}
