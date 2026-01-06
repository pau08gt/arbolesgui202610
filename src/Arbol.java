public class Arbol {
    private Nodo raiz;

    public Arbol() {
        raiz=null;
    }

    private void insertar(Nodo actual,Computador cpu){
        if(cpu.getId()<actual.getCpu().getId()){
            if(actual.getIzquierdo()==null){
                actual.setIzquierdo(new Nodo(cpu,null,null));
            }else{
                insertar(actual.getIzquierdo(),cpu);
            }

        }else{
            if(actual.getDerecho()==null){
                actual.setDerecho(new Nodo(cpu,null,null));
            }else{
                insertar(actual.getDerecho(),cpu);
            }
        }
    }

    public void insertar(Computador cpu){
        if(raiz==null){
            raiz=new Nodo(cpu,null,null);
        }else{
            insertar(raiz,cpu);
        }
    }

    private String preOrden(Nodo actual){
        if(actual!=null){
            return actual.getCpu().toString()+
                    preOrden(actual.getIzquierdo())+
                    preOrden(actual.getDerecho());
        }else{
            return "";
        }
    }

    public String preOrden(){
        if(raiz==null){
            return "No hay elementos";
        }else{
            return preOrden(raiz);
        }
    }

    private float sumaPrecio(Nodo actual){
        if(actual!=null){
            return actual.getCpu().getPrecio()+
                    sumaPrecio(actual.getIzquierdo())+
                    sumaPrecio(actual.getDerecho());
        }return 0;
    }
    public float sumaPrecio(){
        if(raiz==null){
            return 0;
        }else{
            return sumaPrecio(raiz);
        }
    }

    public void predefinir() {
        insertar(new Computador(100,"HP",1000f,16,512));
        insertar(new Computador(50,"Lenovo",500f,16,960));
        insertar(new Computador(20,"HP",200f,8,256));
        insertar(new Computador(120,"Lenovo",100f,16,128));
        insertar(new Computador(119,"HP",300f,32,512));
    }
}
