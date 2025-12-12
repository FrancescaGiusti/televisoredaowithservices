package it.prova.service.televisore;

import it.prova.dao.televisore.TelevisoreDAO;
import it.prova.model.Televisore;

import java.time.LocalDate;
import java.util.List;

public interface TelevisoreService {
    public void setTelevisoreDAO(TelevisoreDAO televisoreDAO);

    public List<Televisore> listAll() throws Exception;

    public Televisore findById(Long idInput) throws Exception;

    public int aggiorna(Televisore input) throws Exception;

    public int inserisciNuovo(Televisore input) throws Exception;

    public int rimuovi(Long idDaRimuovere) throws Exception;

    public List<Televisore> findByExample(Televisore input) throws Exception;

    public Televisore cercaIlPiuGrande() throws Exception;

    public int quantiTelevisoriProdottiTraDueDate(LocalDate datebefore, LocalDate dateafter) throws Exception;

    public List<String> marcheTelevisoriProdottiTraDueDate(LocalDate datebefore, LocalDate dateafter) throws Exception;
}
