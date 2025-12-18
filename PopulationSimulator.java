//Stelios Syrros
//cse94805
//4805
import java.util.Random;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.Scanner;
class PopulationSimulator
{
	Scanner input = new Scanner(System.in);
	private Grid gameGrid = new Grid();
	private HashSet<Rabbit> rabbitSet = new HashSet<Rabbit>();
	private HashSet<Fox> foxSet = new HashSet<Fox>();
	private int NUM_OF_FOXES=5;
	private int NUM_OF_RABBITS=100;

	public PopulationSimulator() {
        populateGrid(); 
    }
	
	private void populateGrid(){
		for (int i=0; i<NUM_OF_FOXES; i++){
			Fox f1 = new Fox();
			gameGrid.addRandomly(f1);
			foxSet.add(f1);
		}
		for (int j=0; j<NUM_OF_RABBITS; j++){
			Rabbit r1 = new Rabbit();
			gameGrid.addRandomly(r1);
			rabbitSet.add(r1);
		}
	}
	
	private int[] handleFoxes(){
		int foxesBorn = 0;
		int foxesDied = 0;
		ArrayList<Fox> newFoxes = new ArrayList<Fox>();
		ArrayList<Fox> deadFoxes = new ArrayList<Fox>();
		for (Fox y :foxSet){
			y.move();
			if (y.starve()){
				deadFoxes.add(y);
				foxesDied++;
				continue;
			}
			if (y.timeToBreed()) {
				Animal baby = y.breed();      
				if (baby != null) {
					newFoxes.add((Fox) baby);
					foxesBorn++;
				}
			}
		}
		for (int i=0; i<newFoxes.size(); i++){
			foxSet.add(newFoxes.get(i));
		}
		for (int y=0; y<deadFoxes.size(); y++){
			foxSet.remove(deadFoxes.get(y));
		}
		return new int[]{foxesBorn, foxesDied};

	}
	
	private int[] handleRabbits(){
		int rabbitsBorn = 0;
		int rabbitsDied = 0;
		ArrayList<Rabbit> eatenRabbit = new ArrayList<Rabbit>();
		ArrayList<Rabbit> aliveRabbit = new ArrayList<Rabbit>();
		for (Rabbit y: rabbitSet){
			if (!y.isEaten()){
				y.move();
				if (y.timeToBreed()){ 
					Animal baby = y.breed();
					if (baby != null) {
						aliveRabbit.add((Rabbit) baby);
						rabbitsBorn++;
					}
				}
			}
			else{
				eatenRabbit.add(y);
				rabbitsDied++;

			}
		}
		for (int i=0; i<aliveRabbit.size(); i++){
			rabbitSet.add(aliveRabbit.get(i));
		}
		for (int y=0; y<eatenRabbit.size(); y++){
			rabbitSet.remove(eatenRabbit.get(y));
		}
		return new int[]{rabbitsBorn, rabbitsDied};

	}
	
	public void simulate(int numberOfSteps) {
		Scanner input = new Scanner(System.in);

		for (int step = 1; step <= numberOfSteps; step++) {

			System.out.println(rabbitSet.size() + " rabbits and " + foxSet.size() + " foxes");
			System.out.println(gameGrid);

			System.out.print("Press ENTER to continue to the next step...");
			input.nextLine();

			int[] foxStats = handleFoxes();       
			int[] rabbitStats = handleRabbits();  

			System.out.println("\nStep " + step + " summary:");
			System.out.println("  +" + rabbitStats[0] + " rabbits born, -" + rabbitStats[1] + " rabbits died");
			System.out.println("  +" + foxStats[0] + " foxes born, -" + foxStats[1] + " foxes died");
			System.out.println();
		}
	}

}