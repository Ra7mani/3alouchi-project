import { Component, OnInit } from '@angular/core';
import { Product } from 'src/app/models/product';
import { ActivatedRoute, Router } from '@angular/router';
import { ProductServiceService } from 'src/app/services/product-service.service';
import { Subcategory } from 'src/app/models/subcategory';
import { SubcategoryServiceService } from 'src/app/services/subcategory-service.service';

@Component({
  selector: 'app-add-sheep',
  templateUrl: './add-sheep.component.html',
  styleUrls: ['./add-sheep.component.css']
})
export class AddSheepComponent implements OnInit {
  

  product : any = {};
  category : Subcategory = new Subcategory(1,"","");
  constructor(private productService: ProductServiceService, private subCategoryService: SubcategoryServiceService ) { }

  ngOnInit(): void {
    this.subCategoryService.findById(1).subscribe(category => {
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
