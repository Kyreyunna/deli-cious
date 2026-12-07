# [Deli-cious]

This is an app for customers at a deli to customize a sandwich however they like.

## Features

- Build one order at a time with any number of sandwiches, drinks and chips
- Sandwiches with a bread, a size of 4, 8 or 12 inches, toppings and an option to toast
- Prices worked out from the size, with extra meat and extra cheese
- Checkout that shows every item with its toppings, each price and the total
- Confirm saves a receipt file, and Cancel throws the order away
- Input checks, so a letter, a blank or a wrong number asks again

## How to run it

1. Clone the repository and open it in IntelliJ
2. Run `App.java`
3. Type 1 to start a new order or 0 to exit the app.

## Screenshots

![The home screen](images/home.png)

![The order screen](images/order.png)

![The receipt](images/receipt.png)

![The checkout](images/checkout.png)

## Interesting code

I thought this code was interesting because it is a good example of polymorphism and "implements". 

```java
for (Topping topping : toppings) {
    total = total.add(topping.getPrice(size));
}
```

## Author

**Kyreyunna Haugabook**, Year Up Java Academy