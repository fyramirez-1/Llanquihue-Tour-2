package model;

public class empleado extends persona {

    private String cargo;

    public empleado(String nombre, String rut,
                    Direccion direccion, String cargo) {

        super(nombre, rut, direccion);
        this.cargo = cargo;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nCargo: " + cargo;
    }
}