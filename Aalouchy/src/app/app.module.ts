import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { HomeComponent } from './component/home/home.component';
import { HeaderComponent } from './component/header/header.component';
import { FooterComponent } from './component/footer/footer.component';
import { LayoutComponent } from './component/layout/layout.component';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';

import { CartComponent } from './component/cart/cart.component';
import { ContactComponent } from './component/contact/contact.component';
import { ShopdetailsComponent } from './component/shopdetails/shopdetails.component';
import { ShopComponent } from './component/shop/shop.component';
import { TastimonialComponent } from './component/tastimonial/tastimonial.component';
import { PagenotfoundComponent } from './component/pagenotfound/pagenotfound.component';
import { CheckoutComponent } from './component/checkout/checkout.component';
import { RouterModule } from '@angular/router';
import { SigninComponent } from './component/signin/signin.component';
import { SignupComponent } from './component/signup/signup.component';


@NgModule({
  declarations: [
    AppComponent,
    HomeComponent,
    HeaderComponent,
    FooterComponent,
    LayoutComponent,
    
    CartComponent,
          ContactComponent,
          ShopdetailsComponent,
          ShopComponent,
          TastimonialComponent,
          PagenotfoundComponent,
          CheckoutComponent,
          SigninComponent,
          SignupComponent,
    
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    HttpClientModule,
    ReactiveFormsModule,
    FormsModule,
    RouterModule
  ],
  providers: [],
  bootstrap: [AppComponent]
})
export class AppModule { }
