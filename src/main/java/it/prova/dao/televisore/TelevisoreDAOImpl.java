package it.prova.dao.televisore;

import it.prova.dao.AbstractMySQLDAO;
import it.prova.model.Televisore;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TelevisoreDAOImpl extends AbstractMySQLDAO implements TelevisoreDAO{
    @Override
    public List<Televisore> list() throws Exception {
        if (isNotActive())
            throw new Exception("Connessione non attiva. Impossibile effettuare operazioni DAO.");

        ArrayList<Televisore> result = new ArrayList<Televisore>();

        try (Statement ps = connection.createStatement(); ResultSet rs = ps.executeQuery("select * from televisore")) {

            while (rs.next()) {
                Televisore televisoreTemp = new Televisore();
                televisoreTemp.setMarca(rs.getString("marca"));
                televisoreTemp.setModello(rs.getString("modello"));
                televisoreTemp.setPollici(rs.getInt("pollici"));
                televisoreTemp.setDataproduzione(
                        rs.getDate("dataproduzione") != null ? rs.getDate("dataproduzione").toLocalDate() : null);
                televisoreTemp.setId(rs.getLong("ID"));
                result.add(televisoreTemp);
            }

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
        return result;
    }

    @Override
    public Televisore get(Long idInput) throws Exception {
        if (isNotActive())
            throw new Exception("Connessione non attiva. Impossibile effettuare operazioni DAO.");

        if (idInput == null || idInput < 1)
            throw new Exception("Valore di input non ammesso.");

        Televisore result = null;
        try (PreparedStatement ps = connection.prepareStatement("select * from televisore where id=?")) {

            ps.setLong(1, idInput);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    result = new Televisore();
                    result.setMarca(rs.getString("marca"));
                    result.setModello(rs.getString("modello"));
                    result.setPollici(rs.getInt("pollici"));
                    result.setDataproduzione(
                            rs.getDate("dataproduzione") != null ? rs.getDate("dataproduzione").toLocalDate() : null);
                    result.setId(rs.getLong("ID"));
                } else {
                    result = null;
                }
            } // niente catch qui

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
        return result;
    }

    @Override
    public int update(Televisore televisoreInput) throws Exception {

        if (isNotActive())
            throw new Exception("Connessione non attiva. Impossibile effettuare operazioni DAO.");

        if (televisoreInput == null || televisoreInput.getId() == null || televisoreInput.getId() < 1)
            throw new Exception("Valore di input non ammesso.");

        int result = 0;
        try (PreparedStatement ps = connection.prepareStatement(
                "UPDATE televisore SET marca=?, modello=?, pollici=?, dataproduzione=? where id=?;")) {
            ps.setString(1, televisoreInput.getMarca());
            ps.setString(2, televisoreInput.getModello());
            ps.setInt(3, televisoreInput.getPollici());
            ps.setDate(4, java.sql.Date.valueOf(televisoreInput.getDataproduzione()));
            ps.setLong(5, televisoreInput.getId());
            result = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
        return result;
    }

    @Override
    public int insert(Televisore televisoreInput) throws Exception {

        if (isNotActive())
            throw new Exception("Connessione non attiva. Impossibile effettuare operazioni DAO.");

        if (televisoreInput == null)
            throw new Exception("Valore di input non ammesso.");

        int result = 0;
        try (PreparedStatement ps = connection.prepareStatement(
                "INSERT INTO televisore (marca, modello, pollici, dataproduzione) VALUES (?, ?, ?, ?);")) {
            ps.setString(1, televisoreInput.getMarca());
            ps.setString(2, televisoreInput.getModello());
            ps.setInt(3, televisoreInput.getPollici());
            ps.setDate(4, java.sql.Date.valueOf(televisoreInput.getDataproduzione()));
            result = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
        return result;
    }

    @Override
    public int delete(Long idDaRimuovere) throws Exception {

        if (isNotActive())
            throw new Exception("Connessione non attiva. Impossibile effettuare operazioni DAO.");

        if (idDaRimuovere == null || idDaRimuovere < 1)
            throw new Exception("Valore di input non ammesso.");

        int result = 0;
        try (PreparedStatement ps = connection.prepareStatement("DELETE FROM televisore WHERE ID=?")) {
            ps.setLong(1, idDaRimuovere);
            result = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
        return result;
    }

    @Override
    public List<Televisore> findByExample(Televisore example) throws Exception {

        if (isNotActive())
            throw new Exception("Connessione non attiva. Impossibile effettuare operazioni DAO.");

        if (example == null)
            throw new Exception("Valore di input non ammesso.");

        ArrayList<Televisore> result = new ArrayList<Televisore>();

        String query = "select * from televisore where 1=1 ";
        if (example.getMarca() != null && !example.getMarca().isEmpty()) {
            query += " and marca like '" + example.getMarca() + "%' ";
        }

        if (example.getModello() != null && !example.getModello().isEmpty()) {
            query += " and modello like '" + example.getModello() + "%' ";
        }

        if (example.getPollici() != null && example.getPollici()!= 0) {
            query += " and pollici =" + example.getPollici();
        }

        if (example.getDataproduzione() != null) {
            query += " and dataproduzione='" + java.sql.Date.valueOf(example.getDataproduzione()) + "' ";
        }

        try (Statement ps = connection.createStatement()) {
            ResultSet rs = ps.executeQuery(query);

            while (rs.next()) {
                Televisore televisoreTemp = new Televisore();
                televisoreTemp.setMarca(rs.getString("marca"));
                televisoreTemp.setModello(rs.getString("modello"));
                televisoreTemp.setPollici(rs.getInt("pollici"));
                televisoreTemp.setDataproduzione(
                        rs.getDate("dataproduzione") != null ? rs.getDate("dataproduzione").toLocalDate() : null);
                televisoreTemp.setId(rs.getLong("ID"));
                result.add(televisoreTemp);
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
        return result;
    }

    @Override
    public void setConnection(Connection connection) {
        this.connection = connection;
    }

    @Override
    public Televisore findTheBiggestTv() throws Exception {

        if (isNotActive())
            throw new Exception("Connessione non attiva. Impossibile effettuare operazioni DAO.");
        Televisore result = null;

        try (PreparedStatement ps = connection.prepareStatement(
                "Select * from televisore order by pollici DESC")) {
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                result = new Televisore();
                result.setMarca(rs.getString("marca"));
                result.setModello(rs.getString("modello"));
                result.setPollici(rs.getInt("pollici"));
                result.setDataproduzione(
                        rs.getDate("dataproduzione") != null ? rs.getDate("dataproduzione").toLocalDate() : null);
                result.setId(rs.getLong("ID"));
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
        return result;
    }

    @Override
    public int howManyTvProducedBetween(LocalDate datebefore, LocalDate dateafter) throws Exception {
        if (isNotActive())
            throw new Exception("Connessione non attiva. Impossibile effettuare operazioni DAO.");

        int result = 0;
        try (PreparedStatement ps = connection.prepareStatement(
                "Select count(*) from televisore where dataproduzione between ? and ?")) {
            ps.setDate(1, java.sql.Date.valueOf(datebefore));
            ps.setDate(2, java.sql.Date.valueOf(dateafter));
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                result = rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
        return result;
    }

    @Override
    public List<String> brandTvProducedBetween(LocalDate datebefore, LocalDate dateafter) throws Exception {
        if (isNotActive())
            throw new Exception("Connessione non attiva. Impossibile effettuare operazioni DAO.");

        List<String> result = new ArrayList<>();
        String temp = "";

        try (PreparedStatement ps = connection.prepareStatement(
                "Select distinct marca from televisore where dataproduzione between ? and ?")) {
            ps.setDate(1, java.sql.Date.valueOf(datebefore));
            ps.setDate(2, java.sql.Date.valueOf(dateafter));
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                temp = rs.getString("marca");
                result.add(temp);
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
        return result;
    }
}
