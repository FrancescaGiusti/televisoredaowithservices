package it.prova.dao.televisore;

import it.prova.dao.IBaseDAO;
import it.prova.model.Televisore;
import it.prova.service.televisore.TelevisoreService;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

public interface TelevisoreDAO extends IBaseDAO<Televisore> {
    public Televisore findTheBiggestTv() throws Exception;
    public int howManyTvProducedBetween(LocalDate datebefore, LocalDate dateafter) throws Exception;
    public List<String> brandTvProducedBetween(LocalDate datebefore,LocalDate dateafter) throws Exception;
}
