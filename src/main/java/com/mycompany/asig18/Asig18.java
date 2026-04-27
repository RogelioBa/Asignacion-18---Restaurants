/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.asig18;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import java.util.ArrayList;
import java.util.Arrays;
import org.bson.Document;
import org.bson.conversions.Bson;

/**
 *
 * @author Roger Jr
 */
public class Asig18 
{
    public static void main(String[] args) 
    {
        MongoClient cliente = MongoClients.create("mongodb://localhost:27017");
        MongoDatabase db = cliente.getDatabase("restaurantes2DB");
        MongoCollection<Document> col = db.getCollection("cafes");
        
//        Document document = new Document();
//        document.append("name", "Cafe de la Plaza");
//        document.append("Stars", 4.3);
//        document.append("categories", Arrays.asList(new String[]{"Cafe", "Postres", "Desayuno"}));
//        
//        col.insertOne(document);
        
//        ArrayList<Document> lista = new ArrayList<>();
//        
//        lista.add(new Document("name", "Espresso Express")
//                .append("Stars", 4.8)
//                .append("categories", Arrays.asList(new String[]{"Cafe", "Rapido", "TakeAway"})));
//        
//        lista.add(new Document("name", "The tea House")
//                .append("Stars", 3.9)
//                .append("categories", Arrays.asList(new String[]{"Te", "Infusiones", "Postres"})));
//
//        lista.add(new Document("name", "Morning Brew")
//                .append("Stars", 4.0)
//                .append("categories", Arrays.asList(new String[]{"Cafe", "Desayuno", "Bakery"})));   
//        
//        col.insertMany(lista);
        
        System.out.println("Documentos con stars >= 4.5:");
        for(Document d: col.find(Filters.gte("Stars", 4.5))) 
        {
            System.out.println(d.toJson());
        }

        System.out.println("\nDocumentos cuyo nombre contiene Cafe:");
        for(Document d: col.find(Filters.regex("name", ".*Cafe.*", "i"))) 
        {
            System.out.println(d.toJson());
        }

        System.out.println("\nDocumentos con categories que incluyan Postres:");
        for(Document d: col.find(Filters.eq("categories", "Postres"))) 
        {
            System.out.println(d.toJson());
        }

        System.out.println("\nDocumentos con stars entre 3 y 4.3:");
        Bson filtroEstrellas = Filters.and(Filters.gte("Stars", 3), Filters.lte("Stars", 4.3));
        for(Document d: col.find(filtroEstrellas)) 
        {
            System.out.println(d.toJson());
        }

        System.out.println("\nDocumentos cuyo nombre empieza con 'T':");
        for(Document d: col.find(Filters.regex("name", "^T"))) 
        {
            System.out.println(d.toJson());
        }
        
//        col.updateOne(
//                Filters.eq("name", "Morning Brew"), 
//                Updates.set("Stars", 4.5)
//        );
//
//        col.updateMany(
//                Filters.in("categories", Arrays.asList("Bakery", "Desayuno")), 
//                Updates.inc("Stars", 0.2)
//        );
//
//        col.updateOne(
//                Filters.eq("name", "Cafe de la Plaza"),
//                Updates.combine(
//                        Updates.set("phone", "555-111-2222"),
//                        Updates.set("open", true)
//                )
//        );


        col.deleteOne(Filters.eq("name", "Espresso Express"));

        col.deleteMany(Filters.lt("Stars", 4));
        
    }
}
