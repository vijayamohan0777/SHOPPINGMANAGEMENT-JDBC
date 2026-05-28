
public class Controller {

    ProductDAO dao = new ProductDAO();

    public void addProduct(String name,
                           double price,
                           int quantity) {

        Product product =
                new Product(name, price, quantity);

        dao.addProduct(product);
    }

    public void displayProducts() {

        dao.viewProducts();
    }

    public void searchProduct(int id) {

        dao.searchProduct(id);
    }

    public void updateProduct(int id,
                              String name,
                              double price,
                              int quantity) {

        Product product =
                new Product(id, name, price, quantity);

        dao.updateProduct(product);
    }

    public void deleteProduct(int id) {

        dao.deleteProduct(id);
    }
}