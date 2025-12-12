package it.prova.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class Televisore {
    private Long id;
    private String marca;
    private String modello;
    private Integer pollici;
    private LocalDate dataproduzione;

    public Televisore(){}

    public Televisore(String marca, String modello, Integer pollici, LocalDate dataproduzione){
        this.marca = marca;
        this.modello = modello;
        this.pollici = pollici;
        this.dataproduzione = dataproduzione;
    }

    public Televisore(String marca) {
        this.marca = marca;
    }

    public Televisore(Integer pollici) {
        this.pollici = pollici;
    }

    public Televisore(String marca, String modello) {
        this.marca = marca;
        this.modello = modello;
    }

    public Televisore(String marca, String modello, Integer pollici) {
        this.marca = marca;
        this.modello = modello;
        this.pollici = pollici;
    }

    public Televisore(Long id, String marca, String modello, Integer pollici, LocalDate dataproduzione) {
        this.id = id;
        this.marca = marca;
        this.modello = modello;
        this.pollici = pollici;
        this.dataproduzione = dataproduzione;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModello() {
        return modello;
    }

    public void setModello(String modello) {
        this.modello = modello;
    }

    public Integer getPollici() {
        return pollici;
    }

    public void setPollici(Integer pollici) {
        this.pollici = pollici;
    }

    public LocalDate getDataproduzione() {
        return dataproduzione;
    }

    public void setDataproduzione(LocalDate dataproduzione) {
        this.dataproduzione = dataproduzione;
    }

    @Override
    public String toString(){
        String dateCreatedString = dataproduzione != null ? DateTimeFormatter.ofPattern("dd/MM/yyyy").format(dataproduzione)
                : " N.D.";

        return "Televisore [id=" + id + ", marca=" + marca + ", modello=" + modello + ", pollici=" + pollici + ", dataproduzione=" + dateCreatedString + "]";
    }
}
