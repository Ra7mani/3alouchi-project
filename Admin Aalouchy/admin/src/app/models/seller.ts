export class Seller {

    id: number;
    username: string;
    email: string;
    adress: string;
    age: number;
  
    constructor(
      id: number,
      username: string,
      email: string,
      adress: string,
      age: number,
    ) {
      this.id = id;
      this.username = username;
      this.email = email;
      this.adress = adress;
      this.age = age;
    }
}
