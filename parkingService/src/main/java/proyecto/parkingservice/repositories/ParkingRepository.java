package proyecto.parkingservice.repositories;

import java.util.List;
import org.apache.ibatis.session.SqlSession;
import proyecto.parkingservice.config.MyBatisUtil;
import proyecto.parkingservice.model.pojos.Movement;
import proyecto.parkingservice.model.pojos.Space;

public class ParkingRepository {

    public List<Space> findAvailableSpaces() {
        try (SqlSession session =
                     MyBatisUtil.getSqlSessionFactory()
                             .openSession()) {
            return session.selectList(
                    "Parking.findAvailableSpaces");
        } catch (Exception e) {
            e.printStackTrace(); // <-- agrega esto
            throw e;
        }
    }
    
    public Integer spaceExists(
            Integer idEspacio){
        try(SqlSession session =
                MyBatisUtil.getSqlSessionFactory()
                        .openSession()){
            return session.selectOne(
                    "Parking.spaceExists",
                    idEspacio);
        }
    }

    public Integer isSpaceAvailable(
            Integer idEspacio) {

        try (SqlSession session =
                     MyBatisUtil.getSqlSessionFactory()
                             .openSession()) {

            return session.selectOne(
                    "Parking.isSpaceAvailable",
                    idEspacio);
        }
    }

    public void occupySpace(
            Integer idEspacio) {

        try (SqlSession session =
                     MyBatisUtil.getSqlSessionFactory()
                             .openSession()) {

            session.update(
                    "Parking.occupySpace",
                    idEspacio);

            session.commit();
        }
    }

    public void releaseSpace(
            Integer idEspacio) {

        try (SqlSession session =
                     MyBatisUtil.getSqlSessionFactory()
                             .openSession()) {

            session.update(
                    "Parking.releaseSpace",
                    idEspacio);

            session.commit();
        }
    }

    public void insertMovement(
            Movement movement) {

        try (SqlSession session =
                     MyBatisUtil.getSqlSessionFactory()
                             .openSession()) {

            session.insert(
                    "Parking.insertMovement",
                    movement);

            session.commit();
        }
    }

    public Movement findActiveMovementByVehicle(
            Integer idVehiculo) {

        try (SqlSession session =
                     MyBatisUtil.getSqlSessionFactory()
                             .openSession()) {

            return session.selectOne(
                    "Parking.findActiveMovementByVehicle",
                    idVehiculo);
        }
    }

    public void updateExitMovement(
            Movement movement) {

        try (SqlSession session =
                     MyBatisUtil.getSqlSessionFactory()
                             .openSession()) {

            session.update(
                    "Parking.updateExitMovement",
                    movement);

            session.commit();
        }
    }
    
   
}