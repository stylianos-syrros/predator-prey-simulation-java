//Stelios Syrros
//cse94805
//4805
import java.util.Random;
class Grid 
{
	private final int SIZE = 20;
	private Cell[][] grid = new Cell[SIZE][SIZE];
	
	public Grid(){
		for (int i=0; i<SIZE; i++){
			for (int j=0; j<SIZE; j++){
				grid[i][j] = new Cell();
				if (i>0){
					grid[i-1][j].addNeighbor(grid[i][j]);
					grid[i][j].addNeighbor(grid[i-1][j]);
				}
				if (j>0){
					grid[i][j-1].addNeighbor(grid[i][j]);
					grid[i][j].addNeighbor(grid[i][j-1]);
				}
			}
		}
	}
	
	public void addRandomly(Animal an1){
		Random randomGenerator = new Random();
		int rFi = randomGenerator.nextInt(SIZE);
		int rFj = randomGenerator.nextInt(SIZE);
		while (!(grid[rFi][rFj].isEmpty())){
			rFi = randomGenerator.nextInt(SIZE);
			rFj = randomGenerator.nextInt(SIZE);
		}
		grid[rFi][rFj].setAnimal(an1);
		an1.setAnimalCell(grid[rFi][rFj]);
	}
	
	public String toString(){
		String r = "";
		for (int i=0; i<SIZE; i++){
			for (int j=0; j<SIZE; j++){
				if (grid[i][j].isEmpty()){
					r += " ";
					r += "_";
				}
				else if (!(grid[i][j].isEmpty())){
					r += " ";
					r += grid[i][j].getAnimal();
				}
				if (j==19)
				{
					r += "\n";
				}
			}
		}
		return r;
	}
}