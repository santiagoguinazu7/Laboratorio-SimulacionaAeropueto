package Principal;
import Asociador.Asociador;
import Criterio.Criterio;
import Tiempos.*;
import java.util.ArrayList;
public class Replicador {
    private final ArrayList<Double>ocioMin = new ArrayList<>();
    private final ArrayList<Double>ocioMax = new ArrayList<>();
    private final ArrayList<Double>esperaMin = new ArrayList<>();
    private final ArrayList<Double>esperaMax = new ArrayList<>();
    private final ArrayList<Double>esperaMed = new ArrayList<>();
    private final ArrayList<Double>cantArribos = new ArrayList<>();
    private final ArrayList<Double> cantSalidas = new ArrayList<>();
    private final ArrayList<Double>colaMin = new ArrayList<>();
    private final ArrayList<Double>colaMax = new ArrayList<>();
    private final ArrayList<Double>tiempoServer = new ArrayList<>();
    private final ArrayList<Double>tiempoServerMed = new ArrayList<>();
    private final ArrayList<Double>tiempoServerMin = new ArrayList<>();
    private final ArrayList<Double>tiempoServerMax = new ArrayList<>();
    private final ArrayList<ArrayList<Double>>ocio = new ArrayList<>();
    private final ArrayList<ArrayList<Double>>proporcion = new ArrayList<>();
    private final ArrayList<ArrayList<Double>>desgaste = new ArrayList<>();
    private final ArrayList<ArrayList<Double>>ociosMed = new ArrayList<>();
    private final int n;
    private final double tiempoSimulacion;
    private final Rand_S tiempoSalidas;
    private final Rand_A tiempoArribos;
    private final Integer cantServer;
    private final Integer cantColas;
    private final Asociador asociador;
    private final Criterio criterio;

    public Replicador(Builder build){
        this.cantServer = build.cantServer;
        this.cantColas = build.cantColas;
        this.criterio = build.criterio;
        this.tiempoSimulacion = build.tiempoSimulacion;
        this.asociador = build.asociador;
        this.tiempoArribos = build.tiempoArribos;
        this.tiempoSalidas = build.tiempoSalidas;
        this.n = build.n;
    }

    public void replicar() {
        for (int i = 0; i < cantServer; i++) { //Inicializamos las estrucuturas por servidor
            ocio.add(new ArrayList<>());
            ociosMed.add(new ArrayList<>());
            proporcion.add(new ArrayList<>());
            desgaste.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) { //Hacemos n ejececuciones, que en esta caso n=50
            Engine eng = new Engine.Builder().tiempoSimulacion(tiempoSimulacion).servers(cantServer).colas(cantColas)
                    .tiempoSalidas(tiempoSalidas).tiempoArribos(tiempoArribos).criterio(criterio).asociador(asociador)
                    .build();
              eng.run();
              for (int k = 0; k < eng.getCantServers(); k++) { //Almacenamos Estadisticas por servidor
                ocio.get(k).add(eng.getStats().getOcio().get(k));
                ociosMed.get(k).add(eng.getStats().getOcio().get(k) / eng.getStats().getCantSalidas());
                proporcion.get(k).add(eng.getStats().getProporcion_Ociosidad().get(k));
                desgaste.get(k).add(eng.getStats().getDesgastes().get(k));
            }
            ocioMin.add(eng.getStats().getOcioMin());
            ocioMax.add(eng.getStats().getOcioMax());
            esperaMin.add(eng.getStats().getEsperaMin());
            esperaMed.add(eng.getStats().getEspera() / eng.getStats().getCantSalidas());
            esperaMax.add(eng.getStats().getEsperaMax());
            cantArribos.add(eng.getStats().getCantArribos());
            cantSalidas.add(eng.getStats().getCantSalidas());
            colaMin.add((Double) eng.getStats().getColaMin());
            colaMax.add((Double) eng.getStats().getColaMax());
            tiempoServer.add(eng.getStats().getTiempoServer());
            tiempoServerMed.add(eng.getStats().getTiempoServer()/ eng.getStats().getCantArribos());
            tiempoServerMin.add(eng.getStats().getTiempoServerMin());
            tiempoServerMax.add(eng.getStats().getTiempoServerMax());
        }
        System.out.println("             Intervalos de confianza: ");
        System.out.println("==================================================\n");
        System.out.println("    CantSalidas: "+calculoIntervalos(cantSalidas));
        System.out.println("    CantArribos: "+calculoIntervalos(cantArribos));
        System.out.println("    EsperaMin: "+calculoIntervalos(esperaMin));
        System.out.println("    EsperaMed: "+calculoIntervalos(esperaMed));
        System.out.println("    EsperaMax: "+calculoIntervalos(esperaMax));
        System.out.println("    ColaMin: "+calculoIntervalos(colaMin));
        System.out.println("    ColaMax: "+calculoIntervalos(colaMax));
        System.out.println("    TiempoEnSistemaMedio: "+calculoIntervalos(tiempoServerMed));
        System.out.println("    TiempoEnSistemaMax: "+calculoIntervalos(tiempoServerMax));
        System.out.println("    TiempoEnSistemaMin: "+calculoIntervalos(tiempoServerMin));
        System.out.println("    OcioMin: "+calculoIntervalos(ocioMin));
        System.out.println("    OcioMax: "+calculoIntervalos(ocioMax));
        for (int i = 0; i < cantServer; i++) {
            System.out.println("---------------------------------------------------\n");
            System.out.println("    Servidor "+(i+1));
            System.out.println("    Ocio: "+calculoIntervalos(ocio.get(i)));
            System.out.println("    Ocio medio: "+calculoIntervalos(ociosMed.get(i)));
            System.out.println("    Proporcion de ociosidad: "+calculoIntervalos(proporcion.get(i)));
            System.out.println("    Estado de desgaste: "+calculoIntervalos(desgaste.get(i)));
            System.out.println(" ");
        }
        System.out.println("\n==================================================");
    }

    public String calculoIntervalos(ArrayList<Double> data){
        double Media = 0.0;
        double s2 = 0.0;
        double s;
        for (Double value : data)
        {
            Media = Media + value;
        }
        Media = Media / n;
        for (Double value : data) {
            s2 += Math.pow(value - Media, 2);
        }
        s2 = s2 / (n - 1);

        s = Math.sqrt(s2);
        double izq = Media -(1.96*(s/Math.sqrt(n)));
        double der = Media +(1.96*(s/Math.sqrt(n)));
        return "[ "+Math.round((izq) * 100d) / 100d+" , "+Math.round((der) * 100d) / 100d+" ]";
    }

    public static class Builder {
        private Double tiempoSimulacion;
        private Integer cantColas;
        private Integer cantServer;
        private Rand_A tiempoArribos;
        private Rand_S tiempoSalidas;
        private Criterio criterio;
        private Asociador asociador;
        private Integer n;

        public Replicador.Builder tiempoSimulacion(double tiempoSimulacion){
            this.tiempoSimulacion = tiempoSimulacion;
            return this;
        }
        public Replicador.Builder replicaciones(Integer n){
            this.n = n;
            return this;
        }

        public Replicador.Builder colas(int cantColas){
            this.cantColas = cantColas;
            return this;
        }

        public Replicador.Builder servers(int cantServers){
            this.cantServer = cantServers;
            return this;
        }

        public Replicador.Builder tiempoArribos(Rand_A tiempoArribos){
            this.tiempoArribos = tiempoArribos;
            return this;
        }

        public Replicador.Builder tiempoSalidas(Rand_S tiempoSalidas){
            this.tiempoSalidas = tiempoSalidas;
            return this;
        }

        public Replicador.Builder criterio(Criterio criterio){
            this.criterio = criterio;
            return this;
        }

        public Replicador.Builder asociador(Asociador asociador){
            this.asociador = asociador;
            return this;
        }

        public Replicador build(){
            if (n == null || n < 0){
                n = 50;
            }
            return new Replicador(this);
        }
    }
}