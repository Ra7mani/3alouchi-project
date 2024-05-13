import { Component, OnInit } from '@angular/core';
import { Product } from 'src/app/models/product';
import { ProductServiceService } from 'src/app/services/product-service.service';
import { SubcategoryServiceService } from 'src/app/services/subcategory-service.service';

@Component({
  selector: 'app-cows',
  templateUrl: './cows.component.html',
  styleUrls: ['./cows.component.css']
})
export class CowsComponent implements OnInit {

  cowsProducts: Product[] = [];
  

  constructor(private productService: ProductServiceService , private subcategoryservice : SubcategoryServiceService ) {
  }

 
  ngOnInit() {
    this.loadProductsByCategory()
  }

  loadProductsByCategory() {
    this.productService.findAll().subscribe(products => {
      this.cowsProducts = products.filter(product =>  product.subcategory.title === 'cow');
    });
  }
}
