package uniquindio.edu.co.poo.model;

public class CInmubleFactory {

    public static  CInmueble crearInmuble (String tipo){
        switch (tipo.toLowerCase()) {
            case "Apartamento":
                return new Apartamento.ApartamentoBuilder()
                        .ciudad("Armenia")
                        .nHabitaciones(2)
                        .nPisos(5)
                        .precio(2000)
                        .build();

            case "Casa":
                return new Casa.CasaBuilder()
                        .ciudad("Armenia")
                        .nHabitaciones(2)
                        .nPisos(8)
                        .precio(2000)
                        .build();

            case "Finca":
                return new Finca.FincaBuilder()
                        .ciudad("Armenia")
                        .nHabitaciones(2)
                        .nPisos(8)
                        .precio(2000)
                        .build();
            default:
                throw new IllegalArgumentException("Tipo de Inmueble no válido: " + tipo);
        }

}
}
