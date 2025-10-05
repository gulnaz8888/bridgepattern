public class BridgePattern {
    public static void main(String[] args) {
        Clothing cottonShirt = new Shirt(new Cotton());
        cottonShirt.create();

        Clothing leatherJacket = new Jacket(new Leather());
        leatherJacket.create();

        Clothing woolDress = new Dress(new Wool());
        woolDress.create();
    }
}