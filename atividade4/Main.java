
package atividade4;

public class Main {
    public static void main(String[] args) {
        Buraco buraco = new Buraco(10); 
        Cilindro cilindro = new Cilindro(8); 
        Cubo cubo = new Cubo(15); 
        
        CuboAdapter cuboAdaptado = new CuboAdapter(cubo); 
        
        System.out.println("--- Teste do Buraco (Raio 10) ---");
        
        System.out.print("Cilindro (Raio " + cilindro.getRaio() + ") cabe? ");
        System.out.println(buraco.verificatamanho(cilindro) ? "Sim" : "Não");

        System.out.print("Cubo (Lado " + cubo.getLado() + ") cabe? (Raio adaptado: " + cuboAdaptado.getRaio() + ") ");
        System.out.println(buraco.verificatamanho(cuboAdaptado) ? "Sim" : "Não");
        
        Cubo cuboPequeno = new Cubo(12);
        CuboAdapter cuboAdapterPequeno = new CuboAdapter(cuboPequeno);
        System.out.print("Cubo (Lado " + cuboPequeno.getLado() + ") cabe? (Raio adaptado: " + cuboAdapterPequeno.getRaio() + ") ");
        System.out.println(buraco.verificatamanho(cuboAdapterPequeno) ? "Sim" : "Não");
    }
}