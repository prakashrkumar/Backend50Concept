CREATE TABLE my_basket_inventory
(
    id  BIGINT AUTO_INCREMENT NOT NULL,
    quantity INT  NOT NULL,
    product_product_id  BIGINT NULL,
    CONSTRAINT pk_my_basket_inventory PRIMARY KEY(id)
);


ALTER TABLE my_basket_inventory
   ADD CONSTRAINT FK_MY_BASKET_INVENTORY_ON_PRODUCT_PRODUCTID FOREIGN KEY(product_product_id) REFERENCES my_basket_products(product_id)