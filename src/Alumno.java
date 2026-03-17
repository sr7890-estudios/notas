public class Alumno {
    private String Nombre;
    private double Nota;

    public Alumno (String Nombre,double Nota){
        this.Nombre=Nombre;
        this.Nota=Nota;
    }

    public void MostrarEstado (){
        if(Nota>4.0) {
            System.out.println("Nombre: " + Nombre);
            System.out.println("Nota: " + Nota);
            System.out.println("Aprobado");
        }else{
            System.out.println("Nombre: " + Nombre);
            System.out.println("Nota: " + Nota);
            System.out.println("NO APROBADO JAJAJAJA");
        }
    }
}
