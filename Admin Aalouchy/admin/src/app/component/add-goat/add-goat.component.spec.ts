import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AddGoatComponent } from './add-goat.component';

describe('AddGoatComponent', () => {
  let component: AddGoatComponent;
  let fixture: ComponentFixture<AddGoatComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ AddGoatComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(AddGoatComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
