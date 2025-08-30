package org.example;

import org.example.data.CinemaDaoImpl;
import org.example.data.ICinemaDao;
import org.example.domain.Cinema;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        ICinemaDao cinemaDao = new CinemaDaoImpl();

        List<Cinema> cinemaList = cinemaDao.getCinemas();

        for (int i = 0; i < cinemaList.size(); i++) {
            System.out.println(cinemaList.get(i).getId() + " " + cinemaList.get(i).getNombre());
        }

        Cinema cinema = new Cinema();
        cinema.setNombre("Cinema 1");
        cinema.setDireccion("Cinema 1 direccion");
        cinemaDao.addCinema(cinema);

    }
}