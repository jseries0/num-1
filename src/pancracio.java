public class pancracio {
    private String nombre;
    private String especie;
    private int edad;
    private double peso;
    private boolean saludable;

    public pancracio(String nombre, String especie, int edad, double peso, boolean saludable) {
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
        this.peso = peso;
        this.saludable = saludable;
    }


    public String getNombre() {
        return nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public int getEdad() {
        return edad;
    }

    public double getPeso() {
        return peso;
    }

    public boolean getsaludable() {
        return saludable;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public void setSaludable(boolean saludable) {
        this.saludable = saludable;
    }

    public void cambiarsalud(boolean saludable){
        this.saludable=saludable;

    }

    @Override
    public String toString() {
        return "pancracio{" +
                "nombre='" + nombre + '\'' +
                ", especie='" + especie + '\'' +
                ", edad=" + edad +
                ", peso=" + peso +
                ", saludable=" + saludable +
                '}';
    }

    public int cumplirAnios(int cantidad) {
        edad += cantidad;
        return cantidad;
    }

    public int consultarEdad() {
        return edad;
    }

    public double variarPeso(double kilos) {
        this.peso += kilos;

        return peso;
    }

    public double consultarpeso() {
        return peso;
    }

    public boolean enfermedad( boolean estado){
        if (estado = saludable) {
            saludable = true;
            return true;
        } else {
            return false;
        }
    }
    public void mostrarficha (){
        System.out.println("el nombre es : "+nombre);
        System.out.println("la especies es:"+especie);
        System.out.println("su edad es: "+edad);
        System.out.println("su peso es: "+peso);
        System.out.println("su estado es: "+saludable);





    }








}












