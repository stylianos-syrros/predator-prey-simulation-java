//Stelios Syrros
//cse94805
//4805
public class Rabbit extends Animal
{
	private boolean eaten = false;
	
	public void becomeEaten(){
		eaten = true;
	}
	
	public boolean isEaten(){
		return eaten;
	}
	
	public String toString(){
		return "o";
	}
	
	public boolean isRabbit(){
		return true;
	}
	
	public boolean timeToBreed(){
		if (getStepsLive()%3==0){
			return true;
		}
		return false;
	}
	
	public Rabbit giveBirth(){
		return new Rabbit();
	}
	
	public void move(){
		randomMove();
	}
}