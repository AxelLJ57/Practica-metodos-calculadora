public class Operaciones {

    public double suma(double a, double b){
        return a+b;
    }

    public double resta(double a, double b){
        return a-b;
    }

    public double mult(double a, double b){
        return a*b;
    }

    public double div(double a, double b){
        if (b==0){
            System.out.println("No se puede dividir entre 0");
        }
        return a/b;
    }
}
