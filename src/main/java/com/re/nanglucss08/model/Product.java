package com.re.nanglucss08.model;
import jakarta.validation.constraints.*;

public class Product {

    private Long id;

    @NotBlank(message = "Tên không được để trống")
    @Size(min = 5, max = 150, message = "Từ 5-150 ký tự")
    private String productName;

    @NotBlank(message = "Danh mục bắt buộc")
    @Pattern(regexp = "Điện tử|Thời trang|Gia dụng",
            message = "Danh mục không hợp lệ")
    private String category;

    @NotNull(message = "Giá bắt buộc")
    @DecimalMin(value = "0.0", inclusive = false, message = "Phải > 0")
    @DecimalMax(value = "100000000.0", message = "Không vượt 100 triệu")
    private Double price;

    @NotNull(message = "Tồn kho bắt buộc")
    @Min(value = 0, message = ">= 0")
    private Integer stock;

    @Size(max = 500, message = "Tối đa 500 ký tự")
    private String description;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
