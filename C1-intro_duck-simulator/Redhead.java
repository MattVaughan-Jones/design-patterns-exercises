public class Redhead extends Duck {
  public Redhead() {
    quackBehaviour = new Quack();
    flyBehaviour = new FlyWithWings();
  }

  public void display() {
    System.out.println("looks like a Redhead");
  }
}
