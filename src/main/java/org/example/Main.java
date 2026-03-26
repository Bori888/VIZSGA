package org.example;

import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {
        Termek t =new Termek();
        t.beolvas("termekek.txt");

        System.out.println("a legmagassabb ár: "+t.legmagassabAr());
        System.out.println("a különbozö termékkódók ABC szerint: "+t.kulonbozoTermekod());
        System.out.println("az átlagárak ABC szerint: "+t.termekenkentiAtlagAr());
        System.out.println("a 10%al növelt árak: "+t.arPlusz10szazalek());

        }
    }
