abstract class Clothing {
    protected Material material;

    public Clothing(Material material) {
        this.material = material;
    }

    public abstract void create();
}
