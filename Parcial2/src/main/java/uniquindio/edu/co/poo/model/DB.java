package uniquindio.edu.co.poo.model;

import java.util.ArrayList;

public class DB {
    private ArrayList<CInmueble> ListaInmuebles;

    private DB(){
        this.ListaInmuebles = new ArrayList<>();

        ApartaEstudio apartaEstudio = new ApartaEstudio();
        apartaEstudio.encender();

/*CInmueble inmueble1 = CInmuebleFactory.crearInmueble("Apartamento");
        CInmueble inmueble2 = CInmuebleFactory.crearInmueble("Casa");
        CInmueble inmueble3 = CInmuebleFactory.crearInmueble("Finca");


        this.ListaInmuebles.add();
        this.ListaInmuebles.add();
        this.ListaInmuebles.add();
        this.ListaInmuebles.add();
        */

    }

    private static DB instance= new DB();

    public static DB getInstance(){
        if(instance==null){
            instance = new DB();
        } return  instance;
    }

    //Singleton :v

    public ArrayList<CInmueble> getListaInmuebles() {
        return ListaInmuebles;}

    public void setListaInmuebles(ArrayList<CInmueble> listaInmuebles) {
        ListaInmuebles = listaInmuebles;}





}
