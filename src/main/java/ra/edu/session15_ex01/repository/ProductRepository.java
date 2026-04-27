package ra.edu.session15_ex01.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.edu.session15_ex01.model.entity.Product;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    /*
     *  CODE CŨ (SAI):
     * - Dùng LessThan (<) → thiếu trường hợp bằng giá
     * - Không kiểm tra stock → trả về cả sản phẩm hết hàng
     */
    List<Product> findByCategoryAndPriceLessThan(String category, Double maxPrice);


    /*
     *  CODE MỚI (ĐÚNG):
     * - LessThanEqual → giá <= maxPrice
     * - StockQuantityGreaterThan → chỉ lấy sản phẩm còn hàng
     */
    List<Product> findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(
            String category,
            Double maxPrice,
            Integer stockQuantity
    );
}