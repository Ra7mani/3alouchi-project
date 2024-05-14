import { Component, OnInit } from '@angular/core';
import { Product } from 'src/app/models/product';
import { ActivatedRoute, Router } from '@angular/router';
import { ProductServiceService } from 'src/app/services/product-service.service';
import { Subcategory } from 'src/app/models/subcategory';
import { SubcategoryServiceService } from 'src/app/services/subcategory-service.service';

@Component({
  selector: 'app-add-goat',
  templateUrl: './add-goat.component.html',
  styleUrls: ['./add-goat.component.css']
})
export class AddGoatComponent implements OnInit {

  product : any = {};
  category : Subcategory = new Subcategory(4,"","");
  constructor(private productService: ProductServiceService, private subCategoryService: SubcategoryServiceService ) { }

  ngOnInit(): void {
    this.subCategoryService.findById(4).subscribe(category => {
      this.category= category ;
    });
    this.product.subcategory = this.category;
    
  }
 
  onSubmit() {
    this.productService.save(this.product).subscribe(
      response => {
        console.log("Product added successfully: ", response);
        this.product = {};
      },
      error => {
        console.error("Error adding product: ", error);
      }
    );
  }

  gotoUserList() {
  }

}
