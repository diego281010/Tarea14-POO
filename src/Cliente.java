import java.util.Objects;

public class Cliente extends Persona{
    private String codigoCliente;
    private String tipoMembresia;

    public Cliente(String nombre, String correo, int edad, String codigoCliente, String tipoMembresia) {
        super(nombre, correo, edad);
        this.codigoCliente = codigoCliente;
        setTipoMembresia(tipoMembresia);
    }

    public void setTipoMembresia(String tipoMembresia) {
        if (!tipoMembresia.trim().equals("Gold") && !tipoMembresia.trim().equals("Silver") && !tipoMembresia.trim().equals("Premium")) {
            throw new IllegalArgumentException("Error: Tipo de membresia no incluida.");
        }
        this.tipoMembresia = tipoMembresia;
    }

    public String getCodigoCliente() {
        return codigoCliente;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Cliente otro = (Cliente) obj;

        return Objects.equals(codigoCliente, otro.codigoCliente);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigoCliente);
    }

    @Override
    public String toString() {
        return super.toString() + ", Código: " + codigoCliente + ", Membresía: " + tipoMembresia;
    }
}
