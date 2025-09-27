package org.example.application;

import org.example.domaine.enums.HitmanType;
import org.example.domaine.model.Hitman;
import org.example.domaine.service.ScannerService;
import org.example.infrastructure.payload.pagination.PagedResult;
import org.example.infrastructure.service.PaginationService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Application runner
 */
public class Application {

    /**
     * Main method
     *
     * @param args command line arguments
     */
    public static void run(String[] args) {
        print("Welcome to hell");
        ScannerService scannerService = new ScannerService();
        String victime = scannerService.getString("Please enter your name : ");
        print("Welcome to hell %s",victime);
        int reponse = scannerService.getEnumInt("Would you like to kill some people (0/1) : ",new ArrayList<>(Arrays.asList(0, 1)));
        if(reponse==0){
            print("Bruh! You are in hell u must kill some people");
            print("Fuck off bye");
        }
        print("Lets have some fun %s",victime);
        print("This is the list of Hitmen \n");
        ArrayList<Hitman> hitmen = new ArrayList<>();
        hitmen.add(new Hitman("Mohmed" , HitmanType.BOMBER));
        hitmen.add(new Hitman("cdc" , HitmanType.SNIPER));
        hitmen.add(new Hitman("vdvds" , HitmanType.GUNNER));
        hitmen.add(new Hitman("fefzr" , HitmanType.SNIPER));
        hitmen.add(new Hitman("hthtr" , HitmanType.BOMBER));
        PagedResult<Hitman> result =  PaginationService.createPagedResult(hitmen, 0, 3);
        result.Display();
    }

    /**
     * Utility method for formatted printing
     * @param format Format string or object to print
     * @param args Arguments for string formatting
     */
    public static void print(Object format, Object... args) {
        if (args.length > 0) {
            System.out.printf("\n"+format.toString(), args);
        } else {
            System.out.println("\n"+format.toString());
        }
    }
}
