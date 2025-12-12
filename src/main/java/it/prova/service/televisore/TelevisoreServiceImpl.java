package it.prova.service.televisore;

import it.prova.connection.MyConnection;
import it.prova.dao.Constants;
import it.prova.dao.televisore.TelevisoreDAO;
import it.prova.model.Televisore;

import java.sql.Connection;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TelevisoreServiceImpl implements TelevisoreService {

    private TelevisoreDAO televisoreDAO;

    @Override
    public void setTelevisoreDAO(TelevisoreDAO televisoreDAO) {
        this.televisoreDAO = televisoreDAO;
    }

    @Override
    public List<Televisore> listAll() throws Exception {
        List<Televisore> result = new ArrayList<>();
        try (Connection connection = MyConnection.getConnection(Constants.DRIVER_NAME, Constants.CONNECTION_URL)) {

            televisoreDAO.setConnection(connection);

            result = televisoreDAO.list();

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
        return result;
    }

    @Override
    public Televisore findById(Long idInput) throws Exception {
        if (idInput == null || idInput < 1)
            throw new Exception("Valore di input non ammesso.");

        Televisore result = null;
        try (Connection connection = MyConnection.getConnection(Constants.DRIVER_NAME, Constants.CONNECTION_URL)) {

            televisoreDAO.setConnection(connection);

            result = televisoreDAO.get(idInput);

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
        return result;
    }

    @Override
    public int aggiorna(Televisore input) throws Exception {
        if (input == null || input.getId() == null || input.getId() < 1)
            throw new Exception("Valore di input non ammesso.");

        int result = 0;
        try (Connection connection = MyConnection.getConnection(Constants.DRIVER_NAME, Constants.CONNECTION_URL)) {

            televisoreDAO.setConnection(connection);

            result = televisoreDAO.update(input);

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
        return result;
    }

    @Override
    public int inserisciNuovo(Televisore input) throws Exception {
        if (input == null)
            throw new Exception("Valore di input non ammesso.");

        int result = 0;
        try (Connection connection = MyConnection.getConnection(Constants.DRIVER_NAME, Constants.CONNECTION_URL)) {

            televisoreDAO.setConnection(connection);

            result = televisoreDAO.insert(input);

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
        return result;
    }

    @Override
    public int rimuovi(Long idDaRimuovere) throws Exception {
        if (idDaRimuovere == null || idDaRimuovere < 1)
            throw new Exception("Valore di input non ammesso.");

        int result = 0;
        try (Connection connection = MyConnection.getConnection(Constants.DRIVER_NAME, Constants.CONNECTION_URL)) {

            televisoreDAO.setConnection(connection);

            result = televisoreDAO.delete(idDaRimuovere);

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
        return result;
    }

    @Override
    public List<Televisore> findByExample(Televisore input) throws Exception {
        List<Televisore> result = new ArrayList<>();
        try (Connection connection = MyConnection.getConnection(Constants.DRIVER_NAME, Constants.CONNECTION_URL)) {

            televisoreDAO.setConnection(connection);

            result = televisoreDAO.findByExample(input);

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
        return result;
    }

    @Override
    public Televisore cercaIlPiuGrande() throws Exception {
        Televisore result = null;
        try (Connection connection = MyConnection.getConnection(Constants.DRIVER_NAME, Constants.CONNECTION_URL)) {

            televisoreDAO.setConnection(connection);

            result = televisoreDAO.findTheBiggestTv();

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
        return result;
    }

    @Override
    public int quantiTelevisoriProdottiTraDueDate(LocalDate datebefore, LocalDate dateafter) throws Exception {
        int result = 0;
        try (Connection connection = MyConnection.getConnection(Constants.DRIVER_NAME, Constants.CONNECTION_URL)) {

            televisoreDAO.setConnection(connection);

            result = televisoreDAO.howManyTvProducedBetween(datebefore, dateafter);

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
        return result;
    }

    @Override
    public List<String> marcheTelevisoriProdottiTraDueDate(LocalDate datebefore, LocalDate dateafter) throws Exception {
        List<String> result = null;
        try (Connection connection = MyConnection.getConnection(Constants.DRIVER_NAME, Constants.CONNECTION_URL)) {

            televisoreDAO.setConnection(connection);

            result = televisoreDAO.brandTvProducedBetween(datebefore, dateafter);

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
        return result;
    }
}
