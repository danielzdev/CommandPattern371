public class Restaurant {

  public static void main(String[] args) {
    restaurant();
  }

  public static void restaurant() {
    Chef chef = new Chef();
    Waiter waiter = new Waiter();

    // ---- Table 1 orders pasta ----
    System.out.println("\n-- Table 1 orders carbonara pasta: --");
    Order pasta = new PastaOrder(chef, "carbonara");
    waiter.setOrder(pasta); // Waiter gives kitchen order
    waiter.placeOrder(); // Chef cooks order

    // ---- Table 2 orders steak ----
    System.out.println("\n-- Table 2 orders a medium-rare steak: --");
    Order steak = new SteakOrder(chef, "medium-rare");
    waiter.setOrder(steak); // Waiter gives kitchen order
    waiter.placeOrder(); // Chef cooks order
  }
}
