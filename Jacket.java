class Jacket extends Clothing {
    public Jacket(Material material) {
        super(material);
    }

    @Override
    public void create() {
        System.out.print("Jacket ");
        material.produce();
    }
}
