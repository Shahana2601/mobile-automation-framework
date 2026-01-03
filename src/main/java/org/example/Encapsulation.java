package org.example;

class Day1Java {
    private String data;

    public void setData(String data){
        this.data = data;
    }

    public String getData(){
        return data;
    }
}

public class Encapsulation{
    public static void main(String[] args) {
        Day1Java day1Java = new Day1Java();
        day1Java.setData("name");
        System.out.println(day1Java.getData());
    }
}
