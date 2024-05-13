import { Component, OnInit } from '@angular/core';
import { Product } from 'src/app/models/product';
import { ActivatedRoute, Router } from '@angular/router';
import { ProductServiceService } from 'src/app/services/product-service.service';
import { Subcategory } from 'src/app/models/subcategory';
import { SubcategoryServiceService } from 'src/app/services/subcategory-service.service';

@Component({
  selector: 'app-add-cow',
  templateUrl: './add-cow.component.html',
  styleUrls: ['./add-cow.component.css']
})
export class AddCowComponent implements OnInit {
  product : any = {};
  category : Subcategory = new Subcategory(2,"","");
  constructor(private productService: ProductServiceService, private subCategoryService: SubcategoryServiceService ) { }

  ngOnInit(): void {
    this.subCategoryService.findById(2).subscribe(category => {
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
