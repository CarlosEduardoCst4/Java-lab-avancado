package teste.basico.muitospramuitos;

import infra.DAO;
import modelo.basico.muitospramuitos.Sobrinho;
import modelo.basico.muitospramuitos.Tio;

public class NovoTioSobrinho {

    public static void main(String[] args) {

        Tio tia1 = new Tio("Maria");
        Tio tio2 = new Tio("João");

        Sobrinho sobrinho1 = new Sobrinho("Davi");
        Sobrinho sobrinha2 = new Sobrinho("Ana");

        tia1.getSobrinho().add(sobrinho1);
        sobrinho1.getTios().add(tia1);

        tia1.getSobrinho().add(sobrinha2);
        sobrinha2.getTios().add(tia1);

        tio2.getSobrinho().add(sobrinho1);
        sobrinho1.getTios().add(tio2);

        tio2.getSobrinho().add(sobrinha2);
        sobrinha2.getTios().add(tio2);

        DAO<Object> dao = new DAO<>();
        dao.abrirT()
                .incluir(tia1)
                .incluir(tio2)
                .incluir(sobrinho1)
                .incluir(sobrinha2)
                .fecharT()
                .fechar();

    }
}
