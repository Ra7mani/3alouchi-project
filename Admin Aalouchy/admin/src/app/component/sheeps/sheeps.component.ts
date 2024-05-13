import { Component, OnInit } from '@angular/core';
import { Product } from 'src/app/models/product';
import { ProductServiceService } from 'src/app/services/product-service.service';
import { SubcategoryServiceService } from 'src/app/services/subcategory-service.service';


@Component({
  selector: 'app-sheeps',
  templateUrl: './sheeps.component.html',
  styleUrls: ['./sheeps.component.css']
})
export class SheepsComponent implements OnInit {

  sheepsProducts: Product[] = [];
  

  constructor(private productService: ProductServiceService , private subcategoryservice : SubcategoryServiceService ) {
  }

 
  ngOnInit() {
    this.loadProductsByCategory()
  }

  loadProductsByCategory() {
    this.productService.findAll().subscribe(products => {
      this.sheepsProducts = products.filter(product =>  product.subcategory.title === 'sheep');
    });
  }

}
