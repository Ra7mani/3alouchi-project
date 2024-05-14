import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing.module';
import { AppComponent } from './app.component';
import { HeaderComponent } from './component/header/header.component';
import { FooterComponent } from './component/footer/footer.component';
import { HomeComponent } from './component/home/home.component';
import { LayoutComponent } from './component/layout/layout.component';
import { SidebarComponent } from './component/sidebar/sidebar.component';
import { SellersComponent } from './component/sellers/sellers.component';
import { ClientsComponent } from './component/clients/clients.component';
import { HttpClientModule } from '@angular/common/http';
import { SheepsComponent } from './component/sheeps/sheeps.component';
import { GoatsComponent } from './component/goats/goats.component';
import { CowsComponent } from './component/cows/cows.component';
import { AddSheepComponent } from './component/add-sheep/add-sheep.component';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { AddGoatComponent } from './component/add-goat/add-goat.component';
import { AddCowComponent } from './component/add-cow/add-cow.component';
import { PagenotfoundComponent } from './component/pagenotfound/pagenotfound.component';
import { OrdersComponent } from './component/orders/orders.component';
import { SigninComponent } from './component/signin/signin.component';
import { RouterModule } from '@angular/router';
import { AuthGuard } from './auth.guard';
@NgModule({
  declarations: [
    AppComponent,
    HeaderComponent,
    FooterComponent,
    HomeComponent,
    LayoutComponent,
    SidebarComponent,
    SellersComponent,
    ClientsComponent,
    SheepsComponent,
    GoatsComponent,
    CowsComponent,
    AddSheepComponent,
    AddGoatComponent,
    AddCowComponent,
    PagenotfoundComponent,
    OrdersComponent,
    SigninComponent
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    HttpClientModule,
    FormsModule,
    RouterModule,
    ReactiveFormsModule
  ],
  providers: [AuthGuard ],
  bootstrap: [AppComponent]
})
export class AppModule { }
