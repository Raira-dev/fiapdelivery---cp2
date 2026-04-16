package br.com.fiapdelivery.main;
import br.com.fiapdelivery.model.Veiculo;
import br.com.fiapdelivery.model.Caminhao;
import br.com.fiapdelivery.model.Moto;
import br.com.fiapdelivery.model.Pacote;
import br.com.fiapdelivery.model.Rota;

public class Principal {
    public static void main(String[] args) {
    	Veiculo caminhao = new Caminhao("ABC1234", 5000, 6);
        Veiculo moto = new Moto("DEF567", 50, true);
        Veiculo motoSemBau = new Moto("FGH852",30,false);
 
        Pacote pacote = new Pacote("BR999", 10.5);
        Pacote pacote2 = new Pacote("BR147", 10.5);
        Pacote pacote3 = new Pacote("BR369", 5);
        
        Rota rota1 = new Rota(pacote, caminhao);
        Rota rota2 = new Rota(pacote2, moto);
        Rota rota3 = new Rota(pacote3, motoSemBau);
        
        rota1.iniciarEntrega();
        rota2.iniciarEntrega();
        rota3.iniciarEntrega();
    }
}