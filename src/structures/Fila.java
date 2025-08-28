package structures;

public class Fila<T> {
    private No<T> noEntrada;

    public Fila() {
        noEntrada = null;
    }

    public void enqueue(T obj) {
        No noAtual = new No(obj);
        noAtual.setRefNo(noEntrada);
        noEntrada = noAtual;
    }

    public T first() {
        if(!isEmpty()) {
            No primeiroNo = noEntrada;
            while(true) {
                if(primeiroNo.getRefNo() != null) {
                    primeiroNo = primeiroNo.getRefNo();
                } else {
                    break;
                }
            }
            return (T) primeiroNo.getObject();
        }
        return null;
    }

    public T dequeue() {
        if(!isEmpty()) {
            No atual = noEntrada;
            No anterior = noEntrada;
            while(true) {
                if(anterior.getRefNo() != null) {
                    atual = anterior;
                    anterior = anterior.getRefNo();
                } else {
                    atual.setRefNo(null);
                    break;
                }
            }
            return (T) anterior.getObject();
        }
        return null;
    }

    public boolean isEmpty() {
         return noEntrada == null;
    }

    @Override
    public String toString() {
        StringBuilder retorno = new StringBuilder();
        No noAuxiliar = noEntrada;

        if (!isEmpty()) {
            while (noAuxiliar != null) {
                retorno.append("[No{object=").append(noAuxiliar).append("}]-->");
                noAuxiliar = noAuxiliar.getRefNo();
            }
        } else {
            retorno.append("[No{object=null}]");
        }

        return retorno.toString();
    }
}

