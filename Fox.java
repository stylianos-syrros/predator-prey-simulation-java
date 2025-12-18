//Stelios Syrros
//cse94805
//4805
public class Fox extends Animal
{
	private int stepsWthEat = 0;

	public boolean isRabbit(){
		return false;
	}
	
	public boolean timeToBreed(){
		if (getStepsLive()%8==0){
			return true;
		}
		return false;
	}

	public boolean starve() {
		return stepsWthEat >= 3;
	}

	
	public Fox giveBirth(){
		return new Fox();
	}
	
	public void move(){
		if (stepsWthEat >= 3) {
			return;
		}
		for (int i = 0; i < getAnimalCell().getNeighbors().size(); i++) {
        	Cell c1 = getAnimalCell().getNeighbors().get(i);
			if (c1.containsRabbit()) {
                ((Rabbit)c1.getAnimal()).becomeEaten();
				getAnimalCell().removeAnimal();
                setAnimalCell(c1);
                c1.setAnimal(this);
				stepsWthEat = 0;          
				survived();
				return;
			}
		}
		randomMove();
		stepsWthEat++;
	}
	
	public String toString(){
		return "x";
	}
}