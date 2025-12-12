package it.prova.test;

import it.prova.model.Televisore;
import it.prova.service.MyServiceFactory;
import it.prova.service.televisore.TelevisoreService;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

public class TestTelevisore {
    public static void main(String[] args){
        TelevisoreService televisoreService = MyServiceFactory.getTelevisoreServiceImpl();

        try {
            System.out.println("In tabella ci sono " + televisoreService.listAll().size() + " elementi.");

            testInserimentoNuovoTelevisore(televisoreService);
            System.out.println("In tabella ci sono " + televisoreService.listAll().size() + " elementi.");

            testRimozioneTelevisore(televisoreService);
            System.out.println("In tabella ci sono " + televisoreService.listAll().size() + " elementi.");

            testFindByExample(televisoreService);
            System.out.println("In tabella ci sono " + televisoreService.listAll().size() + " elementi.");

            testUpdateTelevisore(televisoreService);
            System.out.println("In tabella ci sono " + televisoreService.listAll().size() + " elementi.");

            testFindTelevisorePiuGrande(televisoreService);
            System.out.println("In tabella ci sono " + televisoreService.listAll().size() + " elementi.");

            testHowManyTvProducedBetween(televisoreService);
            System.out.println("In tabella ci sono " + televisoreService.listAll().size() + " elementi.");

            testbrandTvProducedBetween(televisoreService);
            System.out.println("In tabella ci sono " + televisoreService.listAll().size() + " elementi.");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void testInserimentoNuovoTelevisore(TelevisoreService televisoreService) throws Exception {
        System.out.println(".......testInserimentoNuovoTelevisore inizio.............");
        Televisore newTelevisoreInstance = new Televisore("Sony", "MHG12", 66, LocalDate.now());
        if (televisoreService.inserisciNuovo(newTelevisoreInstance) != 1)
            throw new RuntimeException("testInserimentoNuovoTelevisore FAILED ");

        System.out.println(".......testInserimentoNuovoTelevisore PASSED.............");
    }

    private static void testRimozioneTelevisore(TelevisoreService televisoreService) throws Exception {
        System.out.println(".......testRimozioneTelevisore inizio.............");

        List<Televisore> interoContenutoTabella = televisoreService.listAll();
        if (interoContenutoTabella.isEmpty() || interoContenutoTabella.get(0) == null)
            throw new Exception("Non ho nulla da rimuovere");

        Long idDelPrimo = interoContenutoTabella.get(0).getId();

        Televisore toBeRemoved = televisoreService.findById(idDelPrimo);
        if (televisoreService.rimuovi(toBeRemoved.getId()) != 1)
            throw new RuntimeException("testRimozioneTelevisore FAILED ");

        System.out.println(".......testRimozioneTelevisore PASSED.............");
    }

    private static void testFindByExample(TelevisoreService televisoreService) throws Exception {
        System.out.println(".......testFindByExample inizio.............");

        televisoreService.inserisciNuovo(new Televisore("LG", "202HG", 70, LocalDate.now()));
        televisoreService.inserisciNuovo(new Televisore("LG", "201F1", 55, LocalDate.now()));

        List<Televisore> risultatifindByExample = televisoreService.findByExample(new Televisore("L"));
        if (risultatifindByExample.size() != 2)
            throw new RuntimeException("testFindByExample FAILED ");

        for (Televisore televisoreItem : risultatifindByExample) {
            televisoreService.rimuovi(televisoreItem.getId());
        }

        System.out.println(".......testFindByExample PASSED.............");
    }

    private static void testUpdateTelevisore(TelevisoreService televisoreService) throws Exception {
        System.out.println(".......testUpdateTelevisore inizio.............");

        if (televisoreService.inserisciNuovo(new Televisore("Samsung", "GSFD32", 60, LocalDate.now())) != 1)
            throw new RuntimeException("testUpdateTelevisore: inserimento preliminare FAILED ");

        List<Televisore> risultatifindByExample = televisoreService.findByExample(new Televisore("Samsung", "GSFD32"));
        if (risultatifindByExample.size() != 1)
            throw new RuntimeException("testUpdateTelevisore: testFindByExample FAILED ");

        Long idSamsung = risultatifindByExample.get(0).getId();

        String nuovoModello = "GHKJ33";
        Televisore toBeUpdated = televisoreService.findById(idSamsung);
        toBeUpdated.setModello(nuovoModello);
        if (televisoreService.aggiorna(toBeUpdated) != 1)
            throw new RuntimeException("testUpdateTelevisore FAILED ");

        System.out.println(".......testUpdateTelevisore PASSED.............");
    }

    private static void testFindTelevisorePiuGrande(TelevisoreService televisoreService) throws Exception {
        System.out.println(".......testFindTelevisorePiùGrande inizio.............");

        Televisore televisoreProvaGrande = new Televisore("LG", "GSFD22", Integer.MAX_VALUE, LocalDate.now());
        if (televisoreService.inserisciNuovo(televisoreProvaGrande) != 1)
            throw new RuntimeException("testUpdateTelevisore: inserimento preliminare FAILED ");

       Televisore televisoreTest =  televisoreService.cercaIlPiuGrande();
        if (!Objects.equals(televisoreTest.getPollici(), televisoreProvaGrande.getPollici()))
            throw new RuntimeException("testFindTelevisorePiùGrande FAILED ");

        System.out.println(".......testFindTelevisorePiùGrande PASSED.............");
    }

    private static void testHowManyTvProducedBetween(TelevisoreService televisoreService) throws Exception{
        System.out.println(".......testHowManyTvProducedBetween inizio.............");
        List<Televisore> televisoriPrimaInserimento = televisoreService.listAll();
        Televisore televisoreProdottoPrima = new Televisore("LG", "GSFD22", 55, LocalDate.parse("2000-10-10"));
        Televisore televisoreProdottoDopo = new Televisore("Sony", "GSFD673", 58, LocalDate.parse("2000-10-12"));
        Televisore televisoreProdottoInMezzo = new Televisore("Philips", "GS2344", 70, LocalDate.parse("2000-10-11"));
        televisoreService.inserisciNuovo(televisoreProdottoPrima);
        televisoreService.inserisciNuovo(televisoreProdottoDopo);
        televisoreService.inserisciNuovo(televisoreProdottoInMezzo);

        List<Televisore> televisoriDopoInserimento = televisoreService.listAll();

        if ((televisoriPrimaInserimento.size() + 3) != televisoriDopoInserimento.size())
            throw new RuntimeException("testHowManyTvProducedBetween: inserimento preliminare FAILED ");

        int televisoreTraDueDate =  televisoreService.quantiTelevisoriProdottiTraDueDate(LocalDate.parse("2000-10-11"), LocalDate.parse("2000-10-11"));

        if (televisoreTraDueDate != 1)
            throw new RuntimeException("testHowManyTvProducedBetween FAILED ");

        System.out.println(".......testHowManyTvProducedBetween PASSED.............");

    }

    private static void testbrandTvProducedBetween(TelevisoreService televisoreService) throws Exception{
        System.out.println(".......testbrandTvProducedBetween inizio.............");
        List<Televisore> televisoriPrimaInserimento = televisoreService.listAll();
        Televisore televisoreProdottoSeiMesiFa = new Televisore("LG", "GSFD22", 55, LocalDate.now().minusMonths(6));
        Televisore televisoreProdottoOggi = new Televisore("Sony", "GSFD673", 58, LocalDate.now());
        Televisore televisoreProdottoInMezzo = new Televisore("Philips", "GS2344", 70,LocalDate.now().minusMonths(3));
        televisoreService.inserisciNuovo(televisoreProdottoSeiMesiFa);
        televisoreService.inserisciNuovo(televisoreProdottoOggi);
        televisoreService.inserisciNuovo(televisoreProdottoInMezzo);

        List<Televisore> televisoriDopoInserimento = televisoreService.listAll();

        if ((televisoriPrimaInserimento.size() + 3) != televisoriDopoInserimento.size())
            throw new RuntimeException("testbrandTvProducedBetween: inserimento preliminare FAILED ");

        List<String> marcheTelevisoriProdottiTraDueDate =  televisoreService.marcheTelevisoriProdottiTraDueDate(LocalDate.now().minusMonths(3), LocalDate.now().minusMonths(3));

        if (marcheTelevisoriProdottiTraDueDate.size() != 1)
            throw new RuntimeException("testbrandTvProducedBetween FAILED ");

        System.out.println(".......testbrandTvProducedBetween PASSED.............");


    }
}
