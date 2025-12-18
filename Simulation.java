//Stelios Syrros
//cse94805
//4805
import java.util.Scanner;
class Simulation
{
	public static void main(String args[])
	{
		Scanner input = new Scanner(System.in);
		System.out.print("Give the number of steps: ");
		PopulationSimulator gameSimulator = new PopulationSimulator();
		int steps = input.nextInt();
		input.nextLine(); 
		gameSimulator.simulate(steps);
	}
}