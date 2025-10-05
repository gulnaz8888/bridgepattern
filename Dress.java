class Dress extends Clothing {
    public Dress(Material material) {
        super(material);
    }

    @Override
    public void create() {
        System.out.print("Dress ");
        material.produce();
    }
}
