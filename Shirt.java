class Shirt extends Clothing {
    public Shirt(Material material) {
        super(material);
    }

    @Override
    public void create() {
        System.out.print("Shirt ");
        material.produce();
    }
}