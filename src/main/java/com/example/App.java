package com.example;

import com.example.grasp.Address;
import com.example.grasp.User;

public class App 
{
    public static void main( String[] args )
    {
        User user = new User("Tomas");
        Address address = new Address("Oberhausen", "Hauptstraße", "12A");

        // присваиваем адрес пользователю
        user.setAddress(address);

        // выводим данные
        user.printUserInfo();

        // проверяем доступ через getAddress()
        System.out.println("Address via getAddress(): " + user.getAddress());    }
}
