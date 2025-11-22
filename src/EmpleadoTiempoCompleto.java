public class EmpleadoTiempoCompleto extends Empleado {
    private float bono;

    public EmpleadoTiempoCompleto(String nombre, int salarioBase, float bono) {
        super(nombre, salarioBase);
        this.bono = bono;
    }

    public float getBono() {
        return bono;
    }

    public void setBono(float bono) {
        this.bono = bono;
    }
    public float cacularSalarioTotal(){
        return this.getSalarioBase () + this.bono;
    }
}
