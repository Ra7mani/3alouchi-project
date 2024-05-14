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
    //localStorage.clear();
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

  addToCart(product: any): void {
    // Récupérer le panier du localStorage
    const cartString = localStorage.getItem('cart');
    let cart: any[] = [];
    
    // Vérifier si le panier existe dans le localStorage
    if (cartString) {
        cart = JSON.parse(cartString);
    }

    // Ajouter le produit au panier
    cart.push(product);
    
    // Mettre à jour le panier dans le localStorage
    localStorage.setItem('cart', JSON.stringify(cart));
}

isProductAddedToCart(product: any): boolean {
    // Récupérer le panier du localStorage
    const cartString = localStorage.getItem('cart');

    // Vérifier si le panier existe dans le localStorage
    if (cartString) {
        const cart = JSON.parse(cartString);
        // Vérifier si le produit est déjà dans le panier
        return cart.some((item: any) => item.id === product.id);
    }

    return false;
}

}
