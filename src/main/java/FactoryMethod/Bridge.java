package FactoryMethod;

public class Bridge implements ConstructionInterface {
  public void build() {
    System.out.println("Constructing Bridges");
  }
}