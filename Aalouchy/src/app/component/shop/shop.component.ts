import { Component, OnInit } from '@angular/core';
import { ProductServiceService } from 'src/app/services/product-service.service';
import { SubcategoryServiceService } from 'src/app/services/subcategory-service.service';

@Component({
  selector: 'app-shop',
  templateUrl: './shop.component.html',
  styleUrls: ['./shop.component.css']
})
export class ShopComponent implements OnInit {
  Categories: any;
  products: any;
  productCountByCategory: { [key: string]: number } = {};
  displayedSubcategories: Set<string> = new Set(); 

  constructor(
    private serviceproduct: ProductServiceService,
    private servicecategorie: SubcategoryServiceService
  ) { }

  ngOnInit(): void {
    this.getallcategories();
    this.getallproducts();
  }
  
  getallcategories() {
    this.servicecategorie.getall().subscribe((res: any) => {
      this.Categories = res['data'];
      console.log("List of categories : ", this.Categories);
    });
  }

  getallproducts() {
    this.serviceproduct.getall().subscribe((res: any) => {
      this.products = res['data'];
      console.log("List of products : ", this.products);

      this.displayedSubcategories.clear();

      for (let product of this.products) {
        const subcategoryTitle = product.subcategory.title;
        
        if (!this.displayedSubcategories.has(subcategoryTitle)) {
          this.displayedSubcategories.add(subcategoryTitle);

          console.log("Subcategory: ", this.displayedSubcategories);
        }
      }

      for (let product of this.products) {
        const subcategoryTitle = product.subcategory.title;
        
        this.productCountByCategory[subcategoryTitle] = (this.productCountByCategory[subcategoryTitle] || 0) + 1;
      }

      const uniqueSubcategoryTitles = new Set();




      console.log("Product count by category: ", this.productCountByCategory);
    });
  }
}
