public class PastaOrder implements Order {

  private Chef chef;
  private String style;

  public PastaOrder(Chef chef, String style) {
    this.chef = chef;
    this.style = style;
  }

  @Override
  public void execute() {
    this.chef.cookPasta(this.style);
  }
}
