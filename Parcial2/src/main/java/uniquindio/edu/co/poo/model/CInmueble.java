package uniquindio.edu.co.poo.model;

public abstract class CInmueble {
    private String ciudad;
    private int nHabitaciones;
    private int nPisos;
    private double precio;

    public CInmueble(String ciudad, int nHabitaciones, int nPisos, double precio){
        this.ciudad = ciudad;
        this.nHabitaciones = nHabitaciones;
        this.nPisos = nPisos;
        this.precio = precio;
    }


    public String getCiudad() {
        return ciudad;}

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;}

    public int getnHabitaciones() {
        return nHabitaciones;}

    public void setnHabitaciones(int nHabitaciones) {
        this.nHabitaciones = nHabitaciones;}

    public int getnPisos() {
        return nPisos;}

    public void setnPisos(int nPisos) {
        this.nPisos = nPisos;}

    public double getPrecio() {
        return precio;}

    public void setPrecio(double precio) {
        this.precio = precio;}



}
