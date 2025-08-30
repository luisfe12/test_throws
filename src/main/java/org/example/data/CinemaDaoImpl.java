package org.example.data;

import org.example.domain.Cinema;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static org.example.connection.ConnectionToSql.getConnection;

public class CinemaDaoImpl implements ICinemaDao {
    @Override
    public List<Cinema> getCinemas() {
        final List<Cinema> cinemas = new ArrayList<>();
        final String sql = "SELECT * FROM cinema";

        final Connection connectionToSql = getConnection();
        PreparedStatement preparedStatement;
        ResultSet resultSet;

        try{
           preparedStatement = connectionToSql.prepareStatement(sql);
           resultSet = preparedStatement.executeQuery();
           while (resultSet.next()) {
               Cinema cinema = new Cinema();
               cinema.setId(resultSet.getInt("id"));
               cinema.setNombre(resultSet.getString("nombre"));
               cinema.setDireccion(resultSet.getString("direccion"));
               cinemas.add(cinema);
           }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }

        return cinemas;
    }

    @Override
    public Boolean addCinema(Cinema cinema) {
        final String sql = "INSERT INTO cinema(nombre,direccion) VALUES(?,?)";

        final Connection connectionToSql = getConnection();
        PreparedStatement preparedStatement;
        ResultSet resultSet;

        try {
            preparedStatement = connectionToSql.prepareStatement(sql);
            preparedStatement.setString(1, cinema.getNombre());
            preparedStatement.setString(2, cinema.getNombre());
            preparedStatement.execute();
            return true;

        } catch (SQLException ex) {
            throw new RuntimeException(ex);
        }
    }
}
