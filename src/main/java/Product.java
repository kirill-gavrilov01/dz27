import java.util.HashMap;

public StorageService.Product getProductById(long id) throws NoSuchProductException {
    if (!products.containsKey(id)) {
        throw new NoSuchProductException("Продукт с указанным ID (" + id + ") отсутствует в хранилище.");
    }
    return (StorageService.Product) products.get(id);
}

private HashMap<Object, Object> products;

public void main() {
}

