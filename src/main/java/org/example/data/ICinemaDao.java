package org.example.data;

import org.example.domain.Cinema;

import java.util.List;

public interface ICinemaDao {

    List<Cinema> getCinemas();
    Boolean addCinema(Cinema cinema);
}
