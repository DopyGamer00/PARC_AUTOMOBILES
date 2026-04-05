package sn.babasarr.l2gl.app.service;

import sn.babasarr.l2gl.app.model.*;
import java.util.*;
import java.util.stream.Collectors;

public class ParcAutoService {
    
   
    public List<Vehicule> filtrerVehicules(List<Vehicule> src, TestVehicule regle) {
        List<Vehicule> resultat = new ArrayList<>();
        for (Vehicule v : src) {
            if (regle.tester(v)) {
                resultat.add(v);
            }
        }
        return resultat;
    }
    
    public <R> List<R> mapperVehicules(List<Vehicule> src, TransformationVehicule<R> f) {
        List<R> resultat = new ArrayList<>();
        for (Vehicule v : src) {
            resultat.add(f.transformer(v));
        }
        return resultat;
    }
    
    public void appliquerSurVehicules(List<Vehicule> src, ActionVehicule action) {
        for (Vehicule v : src) {
            action.agir(v);
        }
    }
    
    public void trierVehicules(List<Vehicule> src, ComparateurVehicule cmp) {
        for (int i = 0; i < src.size() - 1; i++) {
            for (int j = 0; j < src.size() - i - 1; j++) {
                if (cmp.comparer(src.get(j), src.get(j + 1)) > 0) {
                    Vehicule temp = src.get(j);
                    src.set(j, src.get(j + 1));
                    src.set(j + 1, temp);
                }
            }
        }
    }
    
   
    private List<Vehicule> vehicules = new ArrayList<>();
    private Map<String, Vehicule> indexParImmat = new HashMap<>();
    private Map<String, List<Entretien>> entretiensParImmat = new HashMap<>();
    
    public void ajouterVehicule(Vehicule v) {
        vehicules.add(v);
        indexParImmat.put(v.getImmatriculation(), v);
    }
    
    public void supprimerVehicule(String immat) {
        Vehicule v = indexParImmat.remove(immat);
        if (v != null) {
            vehicules.remove(v);
        }
    }
    
    public Vehicule rechercher(String immat) {
        return indexParImmat.get(immat);
    }
    
    
    public Set<Vehicule> vehiculesUniques() {
        return new HashSet<>(vehicules);
    }
    
    
    public void ajouterEntretien(Entretien e) {
        String immat = e.getVehicule().getImmatriculation();
        entretiensParImmat.computeIfAbsent(immat, k -> new ArrayList<>()).add(e);
    }
    
    public List<Entretien> getEntretiens(String immat) {
        return entretiensParImmat.getOrDefault(immat, new ArrayList<>());
    }
    
    
    public List<Vehicule> getVehiculesDisponibles() {
        return vehicules.stream()
                .filter(v -> !v.isEnLocation() && !v.isEnPanne() && !v.isEnRevision())
                .collect(Collectors.toList());
    }
    
    public List<String> getImmatriculationsTriees() {
        return vehicules.stream()
                .map(Vehicule::getImmatriculation)
                .sorted()
                .collect(Collectors.toList());
    }
    
    public List<Vehicule> getTop3Kilometrage() {
        return vehicules.stream()
                .sorted((v1, v2) -> Integer.compare(v2.getKilometrage(), v1.getKilometrage()))
                .limit(3)
                .collect(Collectors.toList());
    }
    
    
    public double getKmMoyen() {
        return vehicules.stream()
                .mapToInt(Vehicule::getKilometrage)
                .average()
                .orElse(0.0);
    }
    
    public Map<String, Long> getNbVehiculesParEtat() {
        return vehicules.stream()
                .collect(Collectors.groupingBy(v -> {
                    if (v.isEnPanne()) return "En panne";
                    if (v.isEnRevision()) return "En revision";
                    if (v.isEnLocation()) return "En location";
                    return "Disponible";
                }, Collectors.counting()));
    }
    
    public Map<String, Integer> getTotalCoutEntretiensParVehicule() {
        return entretiensParImmat.entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> entry.getValue().stream().mapToInt(Entretien::getCoutTotal).sum()
                ));
    }
    
   
    public List<Vehicule> getVehicules() { return vehicules; }
    public Map<String, Vehicule> getIndexParImmat() { return indexParImmat; }
}