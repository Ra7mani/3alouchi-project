import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { HomeComponent } from './component/home/home.component';
import { LayoutComponent } from './component/layout/layout.component';
import { SellersComponent } from './component/sellers/sellers.component';
import { ClientsComponent } from './component/clients/clients.component';
import { CowsComponent } from './component/cows/cows.component';
import { SheepsComponent } from './component/sheeps/sheeps.component';
import { AddSheepComponent } from './component/add-sheep/add-sheep.component';
import { AddCowComponent } from './component/add-cow/add-cow.component';
import { AddGoatComponent } from './component/add-goat/add-goat.component';
import { GoatsComponent } from './component/goats/goats.component';
import { PagenotfoundComponent } from './component/pagenotfound/pagenotfound.component';
import { SigninComponent } from './component/signin/signin.component';
import { AuthGuard } from './auth.guard';

const routes: Routes = [
  {
    path: 'home',
    canActivate:[AuthGuard],
    component: HomeComponent,

    children: [
      { path: '', component: LayoutComponent },
      { path: 'sellers', component: SellersComponent },
      { path: 'clients', component: ClientsComponent },
      { path: 'cows', component: CowsComponent },
      { path: 'sheeps', component: SheepsComponent},
      { path: 'goats', component: GoatsComponent },
      { path: 'addSheep', component: AddSheepComponent},
      { path: 'addCow', component: AddCowComponent},
      { path: 'addGoat', component: AddGoatComponent},

    ],
  }, { path: '', redirectTo: '/home', pathMatch: 'full' }, 
//  { path: '**', pathMatch: 'full',  component: PagenotfoundComponent },   
          { path: 'signin', component: SigninComponent},

      
      

];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
