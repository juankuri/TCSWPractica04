/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package org.uv.tcswpractica04;

import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author kuri
 */
public class TCSWPractica04 {

    public static void main(String[] args) {
        Departamento dep = new Departamento();
        dep.setNombre("Sistemas");
        dep.setClave(2L);

        Empleados emp = new Empleados();
        emp.setNombre("Gabriel");
        emp.setDireccion("Av Gabriel");
        emp.setTelefono("987987987");
        emp.setDepartamento(dep);

        Session session = HibernateUtils.getSession();
        Transaction t = session.beginTransaction();
        Departamento d1 = session.get(Departamento.class, 1L);
        d1.setNombre("Otro");
        emp.setDepartamento(d1);
        session.update(emp);

        t.commit();
        System.out.println("se guardo");
    }
}
