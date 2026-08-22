public  class Caneta {
  public String modelo;
 private  float ponta;
 private boolean tampada;
 private String cor;   

public String getModelo() {
  return this.modelo;
}
public float getPonta(){
  return this.ponta;
}

public void setModelo(String m){
this.modelo = m;
}

public void setPonta(Float p){
this.ponta = p;
}

public  Caneta(String c, String m, float p) { //metodo constructor
 this.tampar();
 this.cor = c ;
 this.modelo = m;
 this.ponta = p;
}

public void tampar(){
  this.tampada = true;
}

public void destampar(){
   this.tampada = false;
}




  public  void status(){
    System.out.println(this.getPonta());
    System.out.println(this.getModelo());
    System.out.println(this.cor);
    System.out.println(this.tampada);
   }
} 
