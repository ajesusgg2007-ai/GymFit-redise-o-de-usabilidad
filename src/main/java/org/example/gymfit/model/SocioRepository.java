package org.example.gymfit.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class SocioRepository {
    // Al arrancar carga los socios guardados; si no hay archivo, usa los datos de ejemplo
    private static final ObservableList<Socio> socios = FXCollections.observableArrayList(SociosTsv.cargar());

    public static ObservableList<Socio> getSocios() { return socios; }

    public static void agregar(Socio socio) {
        socios.add(socio);
        SociosTsv.guardar(socios);
    }

    public static void eliminar(Socio socio) {
        socios.remove(socio);
        SociosTsv.guardar(socios);
    }
}
