package org.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class Termek {
    private  final List<String> termekekBetu= new ArrayList<>();
    private  final List<Integer> termekKod= new ArrayList<>();

    public void beolvas(String fajlNev) throws IOException {
        List<String> sorok = Files.readAllLines(Path.of(fajlNev));
        for (String sor : sorok){
            String[] d = sor.split(" ");
            termekekBetu.add(d[0]);
            termekKod.add(Integer.parseInt(d[1]));

        }

    }
    public int legmagassabAr(){
        return Collections.max(termekKod);
    }
    public int legalacsonyabbAr(){
        return Collections.min(termekKod);
    }
    public Set<String> kulonbozoTermekod(){
        return  new HashSet<>(termekekBetu);
    }
    public Map <String,Integer> termekenkentiAtlagAr(){
        Map<String,Integer> map=new HashMap<>();

        for (String b: termekekBetu) {
            map.put(b, map.getOrDefault(b,0)+1);
            }

        return map;
    }
    public List<Double> arPlusz10szazalek(double arany){
        List<Double>ujLista =new ArrayList<>();
        for (int k:termekKod){
            ujLista.add( (k * arany)/100);
        }
        return Collections.unmodifiableList(ujLista);
    }
    public List<Double> arPlusz10szazalek(){
        List<Double>ujLista =new ArrayList<>();
        for (String b: termekekBetu) {
            for (int k:termekKod){
                ujLista.add((k * 10.0)/100);
            }}
        return Collections.unmodifiableList(ujLista);
    }
    
}
