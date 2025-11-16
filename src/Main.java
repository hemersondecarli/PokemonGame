//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    PokemonSelection pokemonSelection = new PokemonSelection();

    System.out.println("Pokemon chosen: "+pokemonSelection.stats.getFirst().name);
    System.out.println("HP: "+pokemonSelection.stats.getFirst().hp);
    System.out.println("Attack Power: "+pokemonSelection.stats.getFirst().attack);
    System.out.println("Defense Power: "+pokemonSelection.stats.getFirst().defense);
    System.out.println("Level: "+pokemonSelection.stats.getFirst().level);
    System.out.println("Current Experience: "+pokemonSelection.stats.getFirst().exp);



}
