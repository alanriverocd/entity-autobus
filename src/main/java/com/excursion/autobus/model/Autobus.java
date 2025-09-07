package com.excursion.autobus.model;

public class Autobus {
    private Long idAutobus;
    private String placa;
    private int capacidad;

    public Long getIdAutobus() { return idAutobus; }
    public void setIdAutobus(Long idAutobus) { this.idAutobus = idAutobus; }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public int getCapacidad() { return capacidad; }
    public void setCapacidad(int capacidad) { this.capacidad = capacidad; }
}