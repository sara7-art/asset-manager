package com.pluralsight;

public class House extends Asset {

    // DATA FIELD
    private String address;
    private int condition;
    private int squareFoot;
    private int lotSize;

    public House(String description, String dateAcquired, double originalCost, String address, int condition, int squareFoot, int lotSize) {

        // CALL THE CONSTRUCTOR OF ASSET (PARENT)
        super(description, dateAcquired, originalCost);

        this.address = address;
        this.condition = condition;
        this.squareFoot = squareFoot;
        this.lotSize = lotSize;


    }

    // GETTERS & SETTERS

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getCondition() {
        return condition;
    }

    public void setCondition(int condition) {
        this.condition = condition;
    }

    public int getSquareFoot() {
        return squareFoot;
    }

    public void setSquareFoot(int squareFoot) {
        this.squareFoot = squareFoot;
    }

    public int getLotSize() {
        return lotSize;
    }

    public void setLotSize(int lotSize) {
        this.lotSize = lotSize;
    }

    // OVERRIDE GET VALUE()

    @Override
    public double getValue() {
        double pricePerSquareFoot = 0;

        // HOUSE VALUE BASED ON CONDITION
        if (condition == 1) {
            pricePerSquareFoot = 180.00;
            System.out.println("Excellent");
        } else if (condition == 2) {
            pricePerSquareFoot = 130.00;
            System.out.println("Good");
        } else if (condition == 3) {
            pricePerSquareFoot = 90.00;
            System.out.println("Fair");
        } else if (condition == 4) {
            pricePerSquareFoot = 80.00;
            System.out.println("Poor");
        }
        return (squareFoot * pricePerSquareFoot) + (lotSize * 0.25);
    }
}

