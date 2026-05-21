package re.bai2_ss7.service;


import org.springframework.stereotype.Service;

@Service
public class ProductService {

    public void addProduct(String name) {

        System.out.println("Đang thêm sản phẩm: " + name);

    }
}

