package FactoryMethod;

public class Highway implements ConstructionInterface {
  public void build() {
    System.out.println("Building highways");
  }
}