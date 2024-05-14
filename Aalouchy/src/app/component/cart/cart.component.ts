import { Component, OnInit } from '@angular/core';
import Swal from 'sweetalert2';

interface CartItem {
  id: number;
  name: string;
  description: string | null;
  price: number;
  image: string;
  quantity: number;
}

@Component({
  selector: 'app-cart',
  templateUrl: './cart.component.html',
  styleUrls: ['./cart.component.css']
})
export class CartComponent implements OnInit {
  cartItems: CartItem[] = [];
  subtotal: number = 0;
  totalPrice: number = 0;
  couponCode: string = ''; 
  couponApplied: boolean = false; 

  constructor() { }

  ngOnInit(): void {
    this.loadCartItems();
  }

  loadCartItems() {
    const cartItemsJson = localStorage.getItem("cart");
    if (cartItemsJson) {
      this.cartItems = JSON.parse(cartItemsJson);
      this.calculatePrices();
    }
  }

  removeItem(item: CartItem) {
    const index = this.cartItems.indexOf(item);
    if (index !== -1) {
      this.cartItems.splice(index, 1);
      localStorage.setItem("cart", JSON.stringify(this.cartItems));
      this.calculatePrices();
    }
  }

  calculatePrices() {
    this.subtotal = this.cartItems.reduce((acc, curr) => acc + (curr.price * 1), 0);
    const shippingCost = 5; 
    this.totalPrice = this.subtotal + shippingCost;
    if (this.couponApplied) {
      this.totalPrice *= 0.9;
    }
  }

  applyCoupon(couponCode: string) {
    if (couponCode === "abyr") {
      this.couponApplied = true;
      this.calculatePrices(); 
    } else {
      Swal.fire({
        icon: "error",
        title: "Oops...",
        text: "Coupon Code went wrong !",
      });
    }
  }
}
