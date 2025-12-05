package poo;

public class Coche {
    
    private double ancho;
    private double alto;
    private double peso;
    private String color;
    private int ruedas;
    private double pesoBase;
    private boolean climatizador;
    private boolean asientosCuero;
    private double precioBase;
    private double precio;
    
    public Coche() {
        ruedas=4;
        alto=2;
        ancho=300;
        color="gris";
        pesoBase=1350.25;
        precioBase=15650.25;
        precio = precioBase;
        peso = pesoBase;
    }
    
    public String dimeDatosGenerales(){
        return "La plataforma del vehiculo tiene " + ruedas + " ruedas" +
         ". Mide " + alto + " metros con un ancho de " + ancho +
         " cm y un peso de plataforma de " + peso + " kg " + "El color del coche es " + color;
    }
    

    public double getPesoBase() {
        return pesoBase;
    }

    public void setPesoBase(double pesoBase) {
        this.pesoBase = pesoBase;
    }

    public String isClimatizador() {
        if(climatizador) return "El coche incorpora climatizador";
        else return "El incorpora aire acondicionado";
    }

    public void setClimatizador(String climatizador) {
        if(climatizador.equalsIgnoreCase("si")) this.climatizador = true;
        else this.climatizador = false;
        setPrecio();
        setPeso();
    }

    public String isAsientosCuero() {
        if(asientosCuero) return "El coche tiene asientos de cuero";
        else return "El coche no tiene asientos de cuero";
    }

    public void setAsientosCuero(String asientosCuero) {
        if(asientosCuero.equalsIgnoreCase("si")) this.asientosCuero = true;
        else this.asientosCuero = false;
        setPrecio();
        setPeso();
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    public double getPrecio() {
        return precio;
    }

    private void setPrecio() {
        if(climatizador) precioBase += 3250.20;
        if(asientosCuero) precioBase += 3500;
        precio = precioBase;
    }
    
    public double getAncho() {
        return ancho;
    }

    public void setAncho(double ancho) {
        this.ancho = ancho;
    }

    public double getAlto() {
        return alto;
    }

    public void setAlto(double alto) {
        this.alto = alto;
    }

    public double getPeso() {
        return peso;
    }

    private void setPeso() {
        if(asientosCuero) pesoBase += 50;
        if(climatizador) pesoBase += 70;
        peso = pesoBase;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String c) {
        color = c;
    }
    
    
    public void setRuedas(int r){
        if(r<3 || r>4){
            System.out.println("El n° de ruedas no puede ser ese");
        } else {
            ruedas = r;
        }
    }
    
    public int getRuedas(){
        return ruedas;
    }
    
    void arracar(){
        
    }
    void frenar(){
        
    }
    void girar(){
    
}
}
