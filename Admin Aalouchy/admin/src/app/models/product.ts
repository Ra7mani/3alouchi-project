import { Subcategory } from "./subcategory";

export class Product {
    id: number;
    description: string;
    image: string;
    name: string;
    price: number;
    subcategory: Subcategory;
  
    constructor(
      id: number,
      description: string,
      image: string,
      name: string,
      price: number,
      subcategory : Subcategory
    ) {
      this.id = id;
      this.description = description;
      this.image = image;
      this.name = name;
      this.price = price;
      this.subcategory = subcategory;
    }
}
