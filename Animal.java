//Stelios Syrros
//cse94805
//4805
import java.util.Random;
public abstract class Animal
{
	private Cell animalCell = new Cell();
	private int stepsLive;
	
	private final Random random = new Random();

	public Animal()
	{
	} 

	public Animal(Cell animalCell, int stepsLive)
	{
		this.animalCell=animalCell;
		this.stepsLive=stepsLive;
	} 
	public abstract boolean isRabbit();
	
	public abstract boolean timeToBreed();
	
	public abstract Animal giveBirth();
	
	public abstract void move();
	
	public Cell getAnimalCell(){
		return animalCell;
	}
	
	public void setAnimalCell(Cell an1){
		animalCell = an1;
	}
	
	public int getStepsLive(){
		return stepsLive;
	}
	
	public void setStepsLive(int sl){
		stepsLive = sl;
	}
	
	public void survived(){
		stepsLive ++;
	}
	
	public void randomMove() {
        if (animalCell == null) {
            return; 
        }

        Cell next = animalCell.getRandomNeighbor();
        if (next != null && next.isEmpty()) {
            animalCell.removeAnimal();
            setAnimalCell(next);
            next.setAnimal(this);
        }

        survived();
    }
	
	public Animal breed(){
		if (animalCell == null) {
            return null;
        }
		if (!timeToBreed()) {
            return null;
        }
		for (int i = 0; i < animalCell.getNeighbors().size(); i++) {
            Cell n = animalCell.getNeighbors().get(i);
            if (n.isEmpty()) {
                Animal baby = giveBirth();
                n.setAnimal(baby);
                baby.setAnimalCell(n);
                return baby;
            }
        }
		return null;
	}
}