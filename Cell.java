//Stelios Syrros
//cse94805
//4805
import java.util.Random;
import java.util.ArrayList;
class Cell
{
	private ArrayList<Cell> neighbors = new ArrayList<Cell>();
	private Animal animal;
	
	public ArrayList<Cell> getNeighbors(){
		return neighbors;
	}
	
	public void addNeighbor(Cell c1){
		neighbors.add(c1);
	}
	
	public Cell getRandomNeighbor(){
		Random randomGenerator = new Random();
		int randomFigure = randomGenerator.nextInt(4);
		if (neighbors.size()==2){
			if (randomFigure<neighbors.size()){
				return neighbors.get(randomFigure);
			}
			return null;
		}
		else if (neighbors.size()==3){
			if (randomFigure<neighbors.size()){
				return neighbors.get(randomFigure);
			}
			return null;
		}
		else if (neighbors.size()==4){
			return neighbors.get(randomFigure);
		}
		return null;
	}

	public Animal getAnimal(){
		return animal;
	}
	
	public void setAnimal(Animal other){
		animal = other;
	}
	
	public void removeAnimal(){
		animal = null;
	}
	
	public boolean isEmpty(){
		if (this.getAnimal() == null){
			return true;
		}
		return false;
	}
	
	public boolean containsRabbit(){
		if (isEmpty()){
			return false;
		}
		else if (getAnimal().isRabbit()){
			return true;
		}
		return false;
	}
}