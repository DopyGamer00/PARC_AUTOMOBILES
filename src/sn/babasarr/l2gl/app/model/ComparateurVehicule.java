package sn.babasarr.l2gl.app.model;

@FunctionalInterface
public interface ComparateurVehicule {
    int comparer(Vehicule v1, Vehicule v2);
}