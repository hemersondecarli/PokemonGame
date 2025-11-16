import java.util.ArrayList;
import java.util.Scanner;

public class PokemonSelection {

    public ArrayList<Stats> stats = new ArrayList<Stats>();

    public PokemonSelection() {


        stats.add(new Stats("Charmander", 100, 5, 5, 1, 0));
    }

     public ArrayList<Stats> getStats(){
         return stats;
        }
}
