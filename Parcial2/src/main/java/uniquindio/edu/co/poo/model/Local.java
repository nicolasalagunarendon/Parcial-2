package uniquindio.edu.co.poo.model;

public class Local extends CInmueble implements Inmueble{
    private String ciudad;
    private int nHabitaciones;
    private int nPisos;
    private double precio;

    public Local(LocalBuilder build){
        super(build.ciudad, build.nHabitaciones,build.nPisos,build.precio);
        this.ciudad = build.ciudad;
        this.nHabitaciones = build.nHabitaciones;
        this.nPisos = build.nPisos;
        this.precio = build.precio;
    }

    public static class LocalBuilder{
        private String ciudad;
        private int nHabitaciones;
        private int nPisos;
        private double precio;

        public LocalBuilder ciudad(String ciudad){
            this.ciudad = ciudad;
            return this;
        }

        public LocalBuilder nHabitaciones(int nHabitaciones){
            this.nHabitaciones = nHabitaciones;
            return this;
        }

        public LocalBuilder nPisos(int nPisos){
            this.nPisos = nPisos;
            return this;
        }

        public LocalBuilder precio(double precio){
            this.precio = precio;
            return this;
        }

        public Local build(){
            return new Local(this);
        }
    }

    @Override
    public void mostrarInmueble(){
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Local" +
                "ciudad='" + ciudad + "\n" +
                "nHabitaciones=" + nHabitaciones + "\n" +
                "nPisos=" + nPisos + "\n" +
                "precio=" + precio + "\n";
    }
}
