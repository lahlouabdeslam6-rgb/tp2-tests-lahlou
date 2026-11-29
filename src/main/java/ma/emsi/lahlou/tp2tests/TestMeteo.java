package ma.emsi.lahlou.tp2tests;

import ma.emsi.lahlou.tp2tests.outil.meteo.MeteoTool;

public class TestMeteo {
    public static void main(String[] args) {
        MeteoTool meteo = new MeteoTool();
        boolean pluie = meteo.isPluiePrevue(34.02, -6.84, 0, 3);
        System.out.println("Rabat, à partir d'aujourd'hui, trois jours : " + (pluie ? "pluie prévue" : "seuil de pluie non dépassé"));
    }
}
