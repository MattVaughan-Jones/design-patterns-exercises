public class MiniDuckSimulator {
  public static void main(String[] args) {
    Duck mallard = new Mallard();
    mallard.performQuack();
    mallard.performFly();

    Duck modelDuck = new ModelDuck();
    modelDuck.performFly();
    modelDuck.setFlyBehaviour(new FlyRocketPowered());
    modelDuck.performFly();
  }

  public void display() {
    System.out.println("I'm a model duck");
  }
}
