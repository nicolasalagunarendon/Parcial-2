package uniquindio.edu.co.poo.model;

public class FincaAdapter implements Inmueble{
    private Finca finca;

    public FincaAdapter(Finca finca) {
        this.finca = finca;
    }

    public Finca getFinca() {
        return finca;
    }

    public void setFinca(Finca finca) {
        this.finca = finca;
    }

    //Adapter
    @Override
    public void mostrarInmueble(){
        this.finca.enseñarContenido();
    }

}
