import { Component, OnInit } from '@angular/core';
import { Product } from 'src/app/models/product';
import { ProductServiceService } from 'src/app/services/product-service.service';
import { SubcategoryServiceService } from 'src/app/services/subcategory-service.service';


@Component({
  selector: 'app-goats',
  templateUrl: './goats.component.html',
  styleUrls: ['./goats.component.css']
})
export class GoatsComponent implements OnInit {

  goatsProducts: Product[] = [];
  

  constructor(private productService: ProductServiceService , private subcategoryservice : SubcategoryServiceService ) {
  }

 
  ngOnInit() {
    this.loadProductsByCategory()
  }

  loadProductsByCategory() {
    this.productService.findAll().subscribe(products => {
      this.goatsProducts = products.filter(product =>  product.subcategory.title === 'goat');
    });
  }
}
