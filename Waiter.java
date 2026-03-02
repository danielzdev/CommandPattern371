public class Waiter {

  private Order order;

  public void setOrder(Order order) {
    System.out.println("  Waiter: Got it, I'll bring this to the kitchen shortly.");
    this.order = order;
  }

  public void placeOrder() {
    System.out.println("  Waiter: Handing order to the kitchen now...");
    this.order.execute();
  }
}
