import examen.royo.Javier.beans.MuestraADN;
import examen.royo.Javier.dao.MuestraADNDAOImpl;
import examen.royo.Javier.motores.MotorFactory;

import java.util.ArrayList;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        MuestraADNDAOImpl mue = new MuestraADNDAOImpl(
                MotorFactory.create(MotorFactory.POSTGRE));
        //test add
        System.out.println("test add Muestra ADN");
        MuestraADN nueva = new MuestraADN();
        nueva.setCodigo("010");
        nueva.setTipo("tipo10");
        nueva.setFechaExtraccion("06/07/2025");
        nueva.getLaboratorio().setId(10);
        mue.add(nueva);

        //test 2 update
        System.out.println("test 2 update");
        MuestraADN upd = new MuestraADN();
        nueva.setCodigo("011");
        nueva.setTipo("tipo11");
        nueva.setFechaExtraccion("06/07/2025");
        nueva.getLaboratorio().setId(1);

        //test 3 FIND
        System.out.println("test 3 find id");
        MuestraADN encontrado = mue.find(1);
        System.out.println(encontrado);

        //test4 FIND ALL
        System.out.println("test 4 find all MUESTRA");
        ArrayList<MuestraADN> todos = mue.findAll();
        for (MuestraADN m : todos) {
            System.out.println(m);
        }

        //test 5 find by laboratorio
        System.out.println("test 5 find by laboratorio");
        ArrayList<MuestraADN> porAgencia = mue.findByLaboratorio(1);
        for (MuestraADN m : porAgencia) {
            System.out.println(m);
        }


    }

}