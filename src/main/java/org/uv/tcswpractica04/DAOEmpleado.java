package org.uv.tcswpractica04;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.hibernate.Session;
import org.hibernate.Transaction;

public class DAOEmpleado implements IDAOGeneral<Empleados, Long> {

    private static final Logger logger = Logger.getLogger(DAOEmpleado.class.getName());

    @Override
    public boolean guardar(Empleados pojo) {
        Session session = HibernateUtils.getSession();
        Transaction t = session.beginTransaction();

        try {
            session.save(pojo);
            t.commit();
            return true;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error al guardar empleado: {0}", e.getMessage());
            return false;
        } finally {
            session.close();
        }
    }

    @Override
    public Empleados eliminar(Long id) {
        Session session = HibernateUtils.getSession();
        Transaction t = session.beginTransaction();

        try {
            Empleados emp = session.get(Empleados.class, id);
            if (emp != null) {
                session.delete(emp);
                t.commit();
                return emp;
            }
            return null;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error al eliminar empleado: {0}", e.getMessage());
            return null;
        } finally {
            session.close();
        }
    }

    @Override
    public Empleados modificar(Empleados pojo, Long id) {
        Session session = HibernateUtils.getSession();
        Transaction t = session.beginTransaction();
        try {
            Empleados emp = session.get(Empleados.class, id);

            if (emp != null) {
                Empleados nuevo = pojo;
                emp.setNombre(nuevo.getNombre());
                emp.setDireccion(nuevo.getDireccion());
                emp.setTelefono(nuevo.getTelefono());

                session.update(emp);
                t.commit();
                return emp;
            }
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error al modificar empleado: {0}", e.getMessage());
            return null;
        } finally {
            session.close();
        }
        return null;
    }

    @Override
    public Empleados findByID(Long id) {
        Session session = HibernateUtils.getSession();
        Empleados emp = null;
        try {
            emp = session.get(Empleados.class, id);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Error al buscar empleado: {0}", e.getMessage());
            return null;
        } finally {
            session.close();
        }
        return emp;
    }

    @Override
    public List findAll() {
        try (Session session = HibernateUtils.getSession()) {
            return session.createQuery("FROM Empleados").list();
        }
    }
}
