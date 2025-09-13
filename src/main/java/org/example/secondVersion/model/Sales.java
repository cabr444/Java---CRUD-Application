package org.example.secondVersion.model;

import java.util.Date;

// SE NECESITA ASOCIAR UN USUARIO A LA COMPRA !!!

public class Sales {
  private int saleCounter = 0;
  private int idSale;
  User user;
  Date saleDate;
  Date expirationDate;

  public Sales() {
  }

  public Sales(int saleCounter, int idSale, Date saleDate, Date expirationDate) {
    this.saleCounter = saleCounter;
    this.idSale = idSale;
    this.saleDate = saleDate;
    this.expirationDate = expirationDate;
  }

  public int getIdSale() {
    return idSale;
  }

  public Date getSaleDate() {
    return saleDate;
  }

  public void setSaleDate(Date saleDate) {
    this.saleDate = saleDate;
  }

  public Date getExpirationDate() {
    return expirationDate;
  }

  public void setExpirationDate(Date expirationDate) {
    this.expirationDate = expirationDate;
  }

  @Override
  public String toString() {
    return "Sales{" +
        "saleCounter=" + saleCounter +
        ", idSale=" + idSale +
        ", user=" + user +
        ", saleDate=" + saleDate +
        ", expirationDate=" + expirationDate +
        '}';
  }
}
