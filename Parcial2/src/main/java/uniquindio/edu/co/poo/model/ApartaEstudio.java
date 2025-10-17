package uniquindio.edu.co.poo.model;

public class ApartaEstudio {

    private SistemaElectrico electrico;
    private SistemaGas gas;

    public ApartaEstudio(){
        this.electrico = new SistemaElectrico();
        this.gas = new SistemaGas();
    }

    public void setElectrico(SistemaElectrico electrico) {
        this.electrico = electrico;
    }

    public SistemaElectrico getElectrico() {
        return electrico;
    }

    public void setGas(SistemaGas gas) {
        this.gas = gas;
    }

    public SistemaGas getGas() {
        return gas;
    }


    public void encender() {
        System.out.println("Iniciando proceso de encendido...");
        if (gas.verificarCombustible()) {
            electrico.encenderSistema();
            System.out.println("✅ La casa funciona correctamente.");
        } else {
            System.out.println("No hay combustible. No se puede encender.");
        }
    }
}
