package atividade3;

public class Main {
	    public static void main(String[] args) {
	        Director director = new Director();

	        System.out.println("=== Construindo Carro Normal ===");
	        BuilderCarroNormal builderNormal = new BuilderCarroNormal();
	        director.makeCarroNormal(builderNormal);
	        Carro carroNormal = builderNormal.getResult();
	        System.out.println(carroNormal);

	        
	        System.out.println("\n=== Construindo Carro Esportivo ===");
	        BuilderCarroEsportivo builderEsportivo = new BuilderCarroEsportivo();
	        director.makeCarroEsportivo(builderEsportivo);
	        Carro carroEsportivo = builderEsportivo.getResult();
	        System.out.println(carroEsportivo);

	        System.out.println("\n=== Construindo Carro SUV ===");
	        BuilderCarroSUV builderSUV = new BuilderCarroSUV();
	        director.makeCarroSUV(builderSUV);
	        Carro carroSUV = builderSUV.getResult();
	        System.out.println(carroSUV);

	        System.out.println("\n=== Construindo Carro Longo ===");
	        BuilderCarroLongo builderLongo = new BuilderCarroLongo();
	        director.makeCarroLongo(builderLongo);
	        Carro carroLongo = builderLongo.getResult();
	        System.out.println(carroLongo);

	        System.out.println("\n=== Construindo Carro Personalizado ===");
	        BuilderCarroNormal builderCustom = new BuilderCarroNormal();
	        builderCustom.reset();
	        builderCustom.setBanco(5);
	        builderCustom.setMotor("1.6 Turbo");
	        builderCustom.setGPS("GPS Premium");
	        builderCustom.setCompBordo("Sistema Avançado");
	        Carro carroCustom = builderCustom.getResult();
	        System.out.println(carroCustom);
	    }
	}
