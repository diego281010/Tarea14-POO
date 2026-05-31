public class Persona {
    private String nombre;
    private String correo;
    private int edad;

    public Persona() { }

    public Persona(String nombre, String correo, int edad) {
        setNombre(nombre);
        setCorreo(correo);
        setEdad(edad);
    }

    public void setCorreo(String correo) {
        if (correo.contains("@") && correo.contains(".com")) {
            this.correo = correo;
        }
    }

    public void setNombre(String nombre) {
        if (!nombre.trim().isEmpty()) {
            this.nombre = nombre;
        }
    }

    public void setEdad(int edad) {
        if (edad > 18 && edad < 68) {
            this.edad = edad;
        }
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public int getEdad() {
        return edad;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre +
                ", Correo: " + correo +
                ", Edad: " + edad;
    }
}
