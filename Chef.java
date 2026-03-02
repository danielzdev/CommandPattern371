/*
 * RECEIVER — knows how to actually cook things
 */

public class Chef {

  public void cookPasta(String style) {
    System.out.println("  Chef: Cooking " + style + " pasta! 🍝");
  }

  public void cookSteak(String doneness) {
    System.out.println("  Chef: Grilling a " + doneness + " steak! 🥩");
  }
}
