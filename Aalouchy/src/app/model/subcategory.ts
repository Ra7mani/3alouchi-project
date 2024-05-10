export class Subcategory {
  id: number;
  description: string;
  title: string;

  constructor(id: number, description: string, title: string) {
    this.id = id;
    this.description = description;
    this.title = title;
  }
}
