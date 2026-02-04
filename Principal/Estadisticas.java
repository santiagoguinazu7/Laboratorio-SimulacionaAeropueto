package Principal;
import Eventos.Evento;
import java.util.ArrayList;
import java.util.List;
public class Estadisticas {
    private List<Double> ocio;
    private double tiempoSimulacion;
    private double ocioMin;
    private double ocioMax;
    private double espera;
    private double esperaMin;
    private double esperaMax;
    private double cantArribos;
    private double cantSalidas;
    private double colaMax;
    private double colaMin;
    private double tiempoServerMax;
    private double tiempoServerMin;
    private double tiempoServer;
    private List<Double> proporcion_Ociosidad;
    private List<Double> ultimaSalida;
    private List<Double> desgastes;

    public Estadisticas(int nroServidores, double tiempoSimulacion) {
        this.ocio = new ArrayList<>();
        this.tiempoSimulacion = tiempoSimulacion;
        this.ocioMin = Integer.MAX_VALUE;
        this.ocioMax = 0;
        this.espera = 0;
        this.esperaMin = Integer.MAX_VALUE;
        this.esperaMax = 0;
        this.cantArribos = 0;
        this.cantSalidas = 0;
        this.colaMin = Integer.MAX_VALUE;
        this.colaMax = 0;
        this.proporcion_Ociosidad = new ArrayList<>();
        this.ultimaSalida = new ArrayList<>();
        this.tiempoServer = 0;
        this.tiempoServerMin = Integer.MAX_VALUE;
        this.tiempoServerMax = 0;
        this.desgastes = new ArrayList<>();
        for (int i = 0; i < nroServidores; i++) {
            ultimaSalida.add(0.0);
            ocio.add(0.0);
        }
    }
    public double getColaMin() {
        return colaMin;
    }
    public void setColaMin(int colaMin) {
        this.colaMin = colaMin;
    }


    public void coleccionarTiempoEnServer(Double salida, Double inic){
        if (salida <= tiempoSimulacion){
            tiempoServer = tiempoServer + (salida - inic);
            if (salida - inic > tiempoServerMax) tiempoServerMax = salida - inic;
            if (salida - inic < tiempoServerMin && salida - inic > 0) tiempoServerMin = salida - inic;
        }else{
            tiempoServer = tiempoServer + (tiempoSimulacion - inic);
            if (tiempoSimulacion - inic > tiempoServerMax) tiempoServerMax = tiempoSimulacion - inic;
            if ((tiempoSimulacion - inic < tiempoServerMin) && (tiempoSimulacion - inic > 0)) tiempoServerMin = tiempoSimulacion - inic;
        }
    }

    public void coleccionarOcio(Evento inic, Evento salida, int indexServer, List<Servidor> servers) {
        coleccionarTiempoEnServer(salida.getClock(), inic.getClock());

        for (int i = 0; i < servers.size(); i++) {
            if (servers.get(i).getEstado() == salida) {
                ocio.set(i, ocio.get(i) + inic.getClock() - ultimaSalida.get(i));
            }
        }

        if (inic.getClock() - ultimaSalida.get(indexServer) > ocioMax)
            ocioMax = inic.getClock() - ultimaSalida.get(indexServer);
        if (inic.getClock() - ultimaSalida.get(indexServer) < ocioMin && inic.getClock() - ultimaSalida.get(indexServer) > 0)
            ocioMin = inic.getClock() - ultimaSalida.get(indexServer);
    }

    public void coleccionarEspera(Evento evt, Evento arribo, Evento salida) {
        coleccionarTiempoEnServer(salida.getClock(), arribo.getClock());
        espera = espera + (evt.getClock() - arribo.getClock());
        if (evt.getClock() - arribo.getClock() > esperaMax) esperaMax = evt.getClock() - arribo.getClock();
        if (evt.getClock() - arribo.getClock() < esperaMin && evt.getClock() - arribo.getClock() > 0) esperaMin = evt.getClock() - arribo.getClock();
    }
    public void setUltimaSalida(int index, double clock) {
        ultimaSalida.set(index, clock);
    }
    public void setCantArribos() {
        this.cantArribos = this.cantArribos + 1;
    }
    public void setCantSalidas()
    {
        this.cantSalidas = this.cantSalidas + 1;
    }
    public double getColaMax() {
        return colaMax;
    }

    public void setColaMax(int colaMax) {
        this.colaMax = colaMax;
    }
    public void verificadorEstadisticas(List<Servidor> servers, double tiempoSimulacion){
        ocioMin = (ocioMin == Integer.MAX_VALUE) ? 0 : ocioMin;
        tiempoServerMin = (tiempoServerMin == Integer.MAX_VALUE) ? 0 : tiempoServerMin;
        esperaMin = (esperaMin == Integer.MAX_VALUE) ? 0 : esperaMin;
        colaMin = (colaMin == Integer.MAX_VALUE) ? colaMax : colaMin;
        for (Servidor server : servers) {
            desgastes.add(server.getDesgaste());
        }
        for (int i = 0; i < ocio.size(); i++) {
            if (servers.get(i).getEstado() == null) {
                ocio.set(i, ocio.get(i) + tiempoSimulacion - ultimaSalida.get(i));
            }
        }
        for(Double ocios : ocio){
            proporcion_Ociosidad.add(Math.round(((ocios / tiempoSimulacion) * 100) * 100d) / 100d);
        }
    }
    public List<Double> getOcio() {
        return ocio;
    }

    public double getOcioMin() {
        return ocioMin;
    }

    public double getOcioMax() {
        return ocioMax;
    }

    public double getEspera() {
        return espera;
    }

    public double getEsperaMin() {
        return esperaMin;
    }

    public double getEsperaMax() {
        return esperaMax;
    }

    public double getCantArribos() {
        return cantArribos;
    }

    public double getCantSalidas() {
        return cantSalidas;
    }

    public double getTiempoServerMax() {
        return tiempoServerMax;
    }

    public double getTiempoServerMin() {
        return tiempoServerMin;
    }

    public double getTiempoServer() {
        return tiempoServer;
    }

    public List<Double> getProporcion_Ociosidad() {
        return proporcion_Ociosidad;
    }
    public List<Double> getDesgastes() {
        return desgastes;
    }
    @Override
    public String toString() {
        return "  Estadisticas:" +
                "\n-------------------------"+
                "\nEspera acumulada: " + espera +
                "\nEspera mínima: " + esperaMin +
                "\nEspera máxima: " + esperaMax +
                "\nEspera media: " + (double)Math.round((espera/ cantSalidas) * 100d) / 100d +
                "\n-------------------------"+
                "\nCantidad de arribos: " + cantArribos +
                "\nCantidad de arribos procesados: " + cantSalidas +
                "\nCola máxima: " + colaMax +
                "\nCola mínima: " + colaMin +
                "\n-------------------------"+
                "\nTiempo acumulado en sistema: "+tiempoServer +
                "\nTiempo máximo en sistema: " + tiempoServerMax +
                "\nTiempo mínimo en sistema: " + tiempoServerMin +
                "\nTiempo medio en sistema: " + (double)Math.round((tiempoServer/cantArribos) * 100d) / 100d +
                "\n-------------------------"+
                "\nOcio acumulado: " + ocio +
                "\nOcio mínimo: " + ocioMin +
                "\nOcio máximo: " + ocioMax +
                "\nProporción de ociosidad: "+ proporcion_Ociosidad + "%" +
                "\n-------------------------"+
                "\nDesgaste de las pistas: " + desgastes;

    }
}
