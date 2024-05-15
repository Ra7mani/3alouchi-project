import { Component, OnInit } from '@angular/core';
import { Observable, forkJoin } from 'rxjs';
import { Order } from 'src/app/model/order';
import { Product } from 'src/app/model/product';
import { Subcategory } from 'src/app/model/subcategory';
import { OrdersService } from 'src/app/services/orders.service';
import { ProductServiceService } from 'src/app/services/product-service.service';
import { SubcategoryServiceService } from 'src/app/services/subcategory-service.service';

@Component({
  selector: 'app-layout',
  templateUrl: './layout.component.html',
  styleUrls: ['./layout.component.css']
})
export class LayoutComponent implements OnInit {
  

  productsWithCategories: Product[] = []; 
  lastEightProducts: Product[] = [];
    sheepsProducts: Product[] = [];
  cowsProducts: Product[] = [];
  goatsProducts: Product[] = [];
  
  orders : any[]= [];

  constructor(private productService: ProductServiceService , private subcategoryservice : SubcategoryServiceService , private ordersservice : OrdersService) {
  }

  ngOnInit() {
    this.loadProductsWithCategories();
    this.loadProductsByCategory();
    this.loadLastEightProducts();
    this.loadOrders();
    
  }

  loadOrders(){
    this.ordersservice.getall().subscribe((res: any) => {
      this.orders = res['data'];
      console.log("List of categories : ", this.orders);
    }
    
    )
  }
  loadProductsByCategory() {
    this.productService.findAll().subscribe(products => {
      this.sheepsProducts = products.filter(product => product.subcategory.title === 'sheep');
      this.cowsProducts = products.filter(product =>  product.subcategory.title === 'cow');
      this.goatsProducts = products.filter(product =>  product.subcategory.title === 'goat');
    });
  }

  loadProductsWithCategories() {
    forkJoin([
      this.productService.findAll(),
      this.subcategoryservice.findAll()
    ]).subscribe(([products, categories]) => {
      // Match product category id with category id to get category title
      this.productsWithCategories = products.map(product => ({
        ...product,
        categoryTitle: categories.find(category => category.id === product.subcategory.id)?.title
      }));
    });
  }

  loadLastEightProducts() {
    this.productService.findAll().subscribe((products) => {
      // Sort products by some criteria to get the last 8
      const sortedProducts = products.sort((a, b) => b.id - a.id); // Assuming products have an id property
  
      // Take the last 8 products
      this.lastEightProducts = sortedProducts.slice(0, 8);
    });
  }
  

}
