public class SteakOrder implements Order {

  private Chef chef;
  private String doneness;

  public SteakOrder(Chef chef, String doneness) {
    this.chef = chef;
    this.doneness = doneness;
  }

  @Override
  public void execute() {
    this.chef.cookSteak(this.doneness);
  }
}
