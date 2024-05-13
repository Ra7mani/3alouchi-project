import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AddSheepComponent } from './add-sheep.component';

describe('AddSheepComponent', () => {
  let component: AddSheepComponent;
  let fixture: ComponentFixture<AddSheepComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ AddSheepComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(AddSheepComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
