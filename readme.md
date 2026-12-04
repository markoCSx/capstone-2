<h1 align="center">Pizza Shop App</h1>
<p align="center"> 
An application to place an order<br>
Cart | Add/Remove | CheckOut | Receipt
</p>

---
## Beginning your order<br>
<details> 
<summary>Step 1. Equip a cart 🛒</summary>

~~~
Please select one of the options presented below
1) New Order -> ✨Receives Cart
0) Exit
~~~
</details> 

<details> 
<summary>Step 2. Build a pizza 🍕</summary>

~~~
Select an Option                                       
1) Add Pizza                                            
└───Select a size                                      
    1) Small    └───Select a Crust                     
    2) Medium       1) Thin      └───Select a Sauce    
    3) Large  ⬅    2) Regular   ⬅   1) Marinara  ⬅   
                    3) Thick         2) Alfredo        
                    4) Cauliflower   3) Pesto          
                                     4) BBQ            
                                     5) Buffalo
                                     6) Olive Oil
                                     7) No Sauce
~~~
</details>
<details>
<summary>Step 3. Add to cart 🍍</summary>

~~~
Select an option                    Add to cart
1) Change size                      (16") Regular Marinara Pizza        24.15
2) Change crust                           Meat Topping(s)
3) Change sauce                                Pepperoni                 4.50
4) Add/Remove meat                      Cheese Topping(s)
5) Add/Remove cheese                          Mozzarella                 3.15
6) Add/Remove regular toppings         Regular Topping(s)
7) Add/Remove seasoning                        Pineapple                 0.00
8) Confirm Pizza ->                 (Y/N)
~~~
</details>
<details> 
<summary>Step 4. Loot drink and garlic knots 🍷</summary>

~~~
Select an Option            Pick a Flavor           Select an Option 
2) Add Drink                1) Pepsi                3) Add Garlic Knots  
 └───Add to cart            2) Coca-Cola            └───Add to cart
     (L) Dr Pepper 3.00     3) Dr Pepper                (4) Garlic Knots 1.50 
     (Y/N)                  4) Health Potion            (Y/N)
                            5) Mana Potion
~~~
</details> 
<details> 
<summary>Step 5. Checkout 💰</summary>

~~~
[20261204-001453.txt](../receipts/20261204-001453.txt)
Pizza(s)---------------------------------
(16") Regular Marinara Pizza        24.15
      Meat Topping(s)
           Pepperoni                 4.50
    Cheese Topping(s)
          Mozzarella                 3.15
   Regular Topping(s)
           Pineapple                 0.00
Drink(s)---------------------------------
(L) Dr Pepper                       3.00 
Side(s)----------------------------------
(4) Garlic Knots                    1.50 
-----------------------------------------
Total                             $28.65
Confirm Purchase (Y/N)
~~~
</details> 
<details>
<summary>UML Flash Bang ⚠️</summary>

![capstone-2-UML.png](src/main/images/capstone-2-UML.png)
</details>
