package com.objects;

public class Phone {
    private int weight;
    private String number;
    private String model;

    public Phone(int weight, String number, String model) {
        this.weight = weight;
        this.number = number;
        this.model = model;
    }

    public Phone(String number, String model) {
        this.number = number;
        this.model = model;
        this.weight = 200;
    }

    public Phone() {
        // Значения по умолчанию
        model = "Неизвестно";
        number = "Неизвестно";
        weight = 210;
    }

    public String getNumber() {
        return this.number;
    }

    public String getModel() {
        return this.model;
    }

    public int getWeight() {
        return this.weight;
    }

    public void receiveCall(String name) {
        System.out.println("Звонит " + name);
    }

    public void receiveCall(String name, String number) {
        System.out.println("Звонит " + name + " с номером " + number);
    }

    public void sendMessage(String number) {
        System.out.println("Сообщение отправлено с номера " + this.number + " на номер " + number);
    }
}
