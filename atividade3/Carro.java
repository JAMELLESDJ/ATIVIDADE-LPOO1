package atividade3;

public class Carro {
	    private int banco;
	    private String motor;
	    private String gps;
	    private String computadorBordo;
	    private String tipo;

	    public void setBanco(int banco) {
	        this.banco = banco;
	    }

	    public void setMotor(String motor) {
	        this.motor = motor;
	    }

	    public void setGPS(String gps) {
	        this.gps = gps;
	    }

	    public void setComputadorBordo(String computadorBordo) {
	        this.computadorBordo = computadorBordo;
	    }

	    public void setTipo(String tipo) {
	        this.tipo = tipo;
	    }

	    @Override
	    public String toString() {
	        return "Carro{" +
	                "tipo='" + tipo + '\'' +
	                ", banco=" + banco +
	                ", motor='" + motor + '\'' +
	                ", gps='" + gps + '\'' +
	                ", computadorBordo='" + computadorBordo + '\'' +
	                '}';
	    }
	}

	interface Builder {
	    void reset();
	    void setMotor(String motor);
	    void setGPS(String gps);
	    void setCompBordo(String cb);
	    void setBanco(int banco);
	    Carro getResult();
	}

	class BuilderCarroNormal implements Builder {
	    private Carro carro;

	    public BuilderCarroNormal() {
	        this.reset();
	    }

	    public void reset() {
	        this.carro = new Carro();
	        this.carro.setTipo("Normal");
	    }

	    public void setMotor(String motor) {
	        this.carro.setMotor(motor);
	    }

	    public void setGPS(String gps) {
	        this.carro.setGPS(gps);
	    }

	    public void setCompBordo(String cb) {
	        this.carro.setComputadorBordo(cb);
	    }

	    public void setBanco(int banco) {
	        this.carro.setBanco(banco);
	    }

	    public Carro getResult() {
	        return this.carro;
	    }
	}

	class BuilderCarroEsportivo implements Builder {
	    private Carro carro;

	    public BuilderCarroEsportivo() {
	        this.reset();
	    }

	    public void reset() {
	        this.carro = new Carro();
	        this.carro.setTipo("Esportivo");
	    }

	    public void setMotor(String motor) {
	        this.carro.setMotor(motor);
	    }

	    public void setGPS(String gps) {
	        this.carro.setGPS(gps);
	    }

	    public void setCompBordo(String cb) {
	        this.carro.setComputadorBordo(cb);
	    }

	    public void setBanco(int banco) {
	        this.carro.setBanco(banco);
	    }

	    public Carro getResult() {
	        return this.carro;
	    }
	}

	class BuilderCarroSUV implements Builder {
	    private Carro carro;

	    public BuilderCarroSUV() {
	        this.reset();
	    }

	    public void reset() {
	        this.carro = new Carro();
	        this.carro.setTipo("SUV");
	    }

	    public void setMotor(String motor) {
	        this.carro.setMotor(motor);
	    }

	    public void setGPS(String gps) {
	        this.carro.setGPS(gps);
	    }

	    public void setCompBordo(String cb) {
	        this.carro.setComputadorBordo(cb);
	    }

	    public void setBanco(int banco) {
	        this.carro.setBanco(banco);
	    }

	    public Carro getResult() {
	        return this.carro;
	    }
	}

	class BuilderCarroLongo implements Builder {
	    private Carro carro;

	    public BuilderCarroLongo() {
	        this.reset();
	    }

	   
	    public void reset() {
	        this.carro = new Carro();
	        this.carro.setTipo("Longo");
	    }

	    public void setMotor(String motor) {
	        this.carro.setMotor(motor);
	    }

	    public void setGPS(String gps) {
	        this.carro.setGPS(gps);
	    }

	    public void setCompBordo(String cb) {
	        this.carro.setComputadorBordo(cb);
	    }

	    public void setBanco(int banco) {
	        this.carro.setBanco(banco);
	    }

	    public Carro getResult() {
	        return this.carro;
	    }
	}

	class Director {
	    private Builder builder;

	    public void setBuilder(Builder builder) {
	        this.builder = builder;
	    }

	    public void makeCarroNormal(Builder builder) {
	        builder.reset();
	        builder.setBanco(4);
	        builder.setMotor("1.0");
	    }

	    public void makeCarroEsportivo(Builder builder) {
	        builder.reset();
	        builder.setBanco(2);
	        builder.setMotor("2.0");
	    }

	    public void makeCarroSUV(Builder builder) {
	        builder.reset();
	        builder.setBanco(7);
	        builder.setMotor("2.5");
	    }

	    public void makeCarroLongo(Builder builder) {
	        builder.reset();
	        builder.setBanco(4);
	        builder.setMotor("1.8");
	        builder.setGPS("GPS x");
	        builder.setCompBordo("CB x");
	    }
	}
