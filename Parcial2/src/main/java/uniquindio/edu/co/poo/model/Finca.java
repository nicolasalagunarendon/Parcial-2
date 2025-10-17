package uniquindio.edu.co.poo.model;

public class Finca extends CInmueble{
    private String ciudad;
    private int nHabitaciones;
    private int nPisos;
    private double precio;

    public Finca(FincaBuilder build){
        super(build.ciudad, build.nHabitaciones,  build.nPisos, build.precio);
        this.ciudad = build.ciudad;
        this.nHabitaciones = build.nHabitaciones;
        this.nPisos = build.nPisos;
        this.precio = build.precio;
    }

    public static class FincaBuilder {
        private String ciudad;
        private int nHabitaciones;
        private int nPisos;
        private double precio;

        public FincaBuilder ciudad(String ciudad) {
            this.ciudad = ciudad;
            return this;
        }

        public FincaBuilder nHabitaciones(int nHabitaciones) {
            this.nHabitaciones = nHabitaciones;
            return this;
        }

        public FincaBuilder nPisos(int nPisos) {
            this.nPisos = nPisos;
            return this;
        }

        public FincaBuilder precio(double precio) {
            this.precio = precio;
            return this;
        }

        public Finca build(){
            return new Finca(this);
        }
    }

    //se requiere adapter
    public void enseñarContenido(){
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Finca" +
                "ciudad='" + ciudad + "\n" +
                "nHabitaciones=" + nHabitaciones + "\n" +
                "nPisos=" + nPisos + "\n" +
                "precio=" + precio + "\n";
    }
}
