package uniquindio.edu.co.poo.model;

public class Apartamento extends CInmueble implements Inmueble{
    private String ciudad;
    private int nHabitaciones;
    private int nPisos;
    private double precio;

    public Apartamento(ApartamentoBuilder build){
        super(build.ciudad, build.nHabitaciones,build.nPisos,build.precio);
        this.ciudad = build.ciudad;
        this.nHabitaciones = build.nHabitaciones;
        this.nPisos = build.nPisos;
        this.precio = build.precio;

    }

    public static class ApartamentoBuilder {
        private String ciudad;
        private int nHabitaciones;
        private int nPisos;
        private double precio;

        public ApartamentoBuilder ciudad(String ciudad) {
            this.ciudad = ciudad;
            return this;
        }

        public ApartamentoBuilder nHabitaciones(int nHabitaciones) {
            this.nHabitaciones = nHabitaciones;
            return this;
        }

        public ApartamentoBuilder nPisos(int nPisos) {
            this.nPisos = nPisos;
            return this;
        }

        public ApartamentoBuilder precio(double precio) {
            this.precio = precio;
            return this;
        }

        public Apartamento build(){
            return new Apartamento(this);
        }
    }

    @Override
    public void mostrarInmueble(){
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Apartamento" +
                "ciudad='" + ciudad + "\n" +
                "nHabitaciones=" + nHabitaciones + "\n" +
                "nPisos=" + nPisos + "\n" +
                "precio=" + precio + "\n";
    }
}
