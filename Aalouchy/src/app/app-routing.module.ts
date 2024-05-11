import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { HomeComponent } from './component/home/home.component';
import { LayoutComponent } from './component/layout/layout.component';
import { CartComponent } from './component/cart/cart.component';
import { ContactComponent } from './component/contact/contact.component';
import { ShopdetailsComponent } from './component/shopdetails/shopdetails.component';
import { ShopComponent } from './component/shop/shop.component';
import { TastimonialComponent } from './component/tastimonial/tastimonial.component';
import { PagenotfoundComponent } from './component/pagenotfound/pagenotfound.component';
import { CheckoutComponent } from './component/checkout/checkout.component';

const routes: Routes = [
  {
    path: 'home',
    component: HomeComponent,
    children: [
      { path: '', component: LayoutComponent },
      
      { path: 'cart', component: CartComponent },
      { path: 'contact', component: ContactComponent },
      { path: 'shopdetails', component: ShopdetailsComponent},
      { path: 'shop', component: ShopComponent},
      { path: 'tastimonial', component: TastimonialComponent},
      { path: 'checkout', component: CheckoutComponent},
      { path: '**', pathMatch: 'full', component: PagenotfoundComponent }, 

      

    ],
  }, { path: '', redirectTo: '/home', pathMatch: 'full' }, 
  { path: '**', pathMatch: 'full',  
  component: PagenotfoundComponent }, 
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
