
package eva1_exam;


public class TestCovid {
    private int edad;
    private String enfermo;
    private double peso;
    private double estatura;
class TestCovid(){
    //constructores
    
   edad=18;
   enfermo=si;
   peso=70;
   estatura=180;
}

public class TestCovid
this.edad=edad;
this.enfermo=enfermo;
this.peso=peso;
this.estatura=estatura;

public void setedad(int E){
edad=E;
}
public void setenfermo(String M){
enfermo=M;
}
public void setpeso(double p){
peso=p;
}
public void setestatura(double A){
estatura=A;
}
public int getedad(){
return edad;
}
public String  getenfermo(){
return enfermo;
}
public double getpeso(){
return peso;
}
public double getestatura(){
return edad;
}
private void calcularimc(){}
// este metodo calcula imc peso/estatura cm *100
//double imc=peso*estatura;
double imc=peso/estatura;

public void tienescovid(){
System.out.println("sistema de deteccion de covid");
if(edad>=65){
System.out.println("primer factor de riesgo                           PERSONAS DE RIESGO ");

}else{
System.out.println("primer factor de riesgo desechado");
}
if(enfermo=si){
System.out.println("segundo factor de riesgo                           PERSONAS DE RIESGO ");
}else{ 
System.out.println("segundo  factor de riesgo desechado"); 
}

if(imc>30){
    System.out.println("segundo factor de riesgo                           PERSONAS DE RIESGO ");
}else {
System.out.println("segundo  factor de riesgo desechado"); 
}
}




}



