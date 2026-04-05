package sn.babasarr.l2gl.app.model;

@FunctionalInterface
public interface TransformationVehicule<R> {
    R transformer(Vehicule vehicule);
}