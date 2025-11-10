import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class MainApp {
    public static void scriere(HashMap<Integer, Carte> lista) {
        try {
            ObjectMapper mapper=new ObjectMapper();
            File file=new File("src/main/resources/carti.json");
            mapper.writeValue(file,lista);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    public static HashMap<Integer,Carte> citire() {
        try {
            File file=new File("src/main/resources/carti.json");
            ObjectMapper mapper=new ObjectMapper();
            HashMap<Integer, Carte> persoane = mapper
                    .readValue(file, new TypeReference<HashMap<Integer, Carte>>(){});
            return persoane;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
    public static void main(String[] args) {
        HashMap<Integer,Carte> carti = citire();
        System.out.println(carti);
        carti.remove(1);
        System.out.println(carti);
        Carte carte1=new Carte("ABC","un prost",1200);
        carti.putIfAbsent(1,carte1);
        carti.putIfAbsent(2,carte1);
        System.out.println(carti);
        scriere(carti);
        for(Carte i : carti.values())
        {
            if (i.autorul().equals("Yuval Noah Harari"))
                
        }
        System.out.println(books);
    }
}
