package proyecto.vehicleservice.repositories;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.session.SqlSession;
import proyecto.vehicleservice.config.MyBatisUtil;
import proyecto.vehicleservice.dto.StatusRequest;
import proyecto.vehicleservice.dto.VehicleRequest;
import proyecto.vehicleservice.model.pojos.Vehicle;

public class VehicleRepository {

    public List<Vehicle> findByUser(Integer idUsuario) {

        try (SqlSession session =
                MyBatisUtil.getSqlSessionFactory().openSession()) {

            List<Vehicle> lista = session.selectList(
                    "Vehicle.findByUser",
                    idUsuario
            );

            System.out.println("Registros encontrados: " + lista.size());

            return lista;
        }
    }
    public void insert(VehicleRequest request){
        try(SqlSession session =
                MyBatisUtil.getSqlSessionFactory().openSession()){

            session.insert(
                    "Vehicle.insertVehicle",
                    request);

            session.commit();
        }
    }
    public Integer countByPlaca(String placa){
        try(SqlSession session =
                MyBatisUtil.getSqlSessionFactory().openSession()){

            return session.selectOne(
                    "Vehicle.countByPlaca",
                    placa);
        }
    }
    public Integer countActiveVehicles(Integer idUsuario){
        try(SqlSession session =
                MyBatisUtil.getSqlSessionFactory().openSession()){

            return session.selectOne(
                    "Vehicle.countActiveVehicles",
                    idUsuario);
        }
    }
    public void update(VehicleRequest request){

        try(SqlSession session =
                MyBatisUtil.getSqlSessionFactory().openSession()){

            session.update(
                    "Vehicle.updateVehicle",
                    request);

            session.commit();
        }
    }
    
    
    public void updateStatus(StatusRequest request){
        try(SqlSession session =
                MyBatisUtil.getSqlSessionFactory().openSession()){

            session.update(
                    "Vehicle.updateStatus",
                    request);

            session.commit();
        }
    }
    
    public Integer countByPlacaUpdate(
            Integer idVehiculo,
            String placa){

        try(SqlSession session =
                MyBatisUtil.getSqlSessionFactory().openSession()){

            Map<String,Object> params =
                    new HashMap<>();

            params.put("idVehiculo", idVehiculo);
            params.put("placa", placa);

            return session.selectOne(
                    "Vehicle.countByPlacaUpdate",
                    params);
        }
    }
    
    public boolean vehicleBelongsToUser(
            Integer idVehiculo,
            Integer idUsuario){

        try(SqlSession session =
                MyBatisUtil.getSqlSessionFactory().openSession()){

            Map<String,Object> params =
                    new HashMap<>();

            params.put("idVehiculo", idVehiculo);
            params.put("idUsuario", idUsuario);

            Integer total = session.selectOne(
                    "Vehicle.vehicleBelongsToUser",
                    params);

            return total > 0;
        }
    }
    
    public Vehicle findActiveVehicleByUserAndPlate(
            Integer idUsuario,
            String placa) {

        try (SqlSession session =
                MyBatisUtil.getSqlSessionFactory()
                        .openSession()) {

            Map<String, Object> params =
                    new HashMap<>();

            params.put("idUsuario", idUsuario);
            params.put("placa", placa);

            return session.selectOne(
                    "Vehicle.findActiveVehicleByUserAndPlate",
                    params);
        }
    }
    
    public Vehicle findByPlate(
            String placa) {
        try (SqlSession session =
                     MyBatisUtil.getSqlSessionFactory()
                             .openSession()) {

            return session.selectOne(
                    "Vehicle.findByPlate",
                    placa);
        }
    }
    
}