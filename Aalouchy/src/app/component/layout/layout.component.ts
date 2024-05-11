import { Component, OnInit } from '@angular/core';
import { Observable, forkJoin } from 'rxjs';
import { Product } from 'src/app/model/product';
import { Subcategory } from 'src/app/model/subcategory';
import { ProductServiceService } from 'src/app/services/product-service.service';
import { SubcategoryServiceService } from 'src/app/services/subcategory-service.service';

@Component({
  selector: 'app-layout',
  templateUrl: './layout.component.html',
  styleUrls: ['./layout.component.css']
})
export class LayoutComponent implements OnInit {
  

  productsWithCategories: Product[] = []; 
  sheepsProducts: Product[] = [];
  cowsProducts: Product[] = [];
  goatsProducts: Product[] = [];

  constructor(private productService: ProductServiceService , private subcategoryservice : SubcategoryServiceService ) {
  }

  ngOnInit() {
    this.loadProductsWithCategories();
    this.loadProductsByCategory()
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
  

}
