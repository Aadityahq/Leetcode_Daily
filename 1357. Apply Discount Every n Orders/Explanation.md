# **LeetCode 1357. Apply Discount Every n Orders**



Medium

HashMap

Design



## **1. Understanding the Problem**

We need to implement a `Cashier` class for a supermarket.

The supermarket has two rules:

1. Every product has a unique ID and a fixed price.
2. Every `n`th customer receives a discount.

We need to calculate the total bill for every customer and apply the discount whenever the customer is eligible.

### **Example**

```
n = 3
discount = 50

products = [1, 2, 3, 4, 5, 6, 7]
prices   = [100, 200, 300, 400, 300, 200, 100]
```

Here:

- Every 3rd customer gets a discount.
- The discount is 50%.

Suppose the first customer purchases:

```
product = [1, 2]
amount  = [1, 2]
```

The total bill is:

\\[ (1 \times 100) + (2 \times 200) = 500 \\]

Since this is the first customer, there is no discount.

Final bill = `500.0`

Now suppose the third customer purchases all seven products once.

Original bill:

\\[ 100+200+300+400+300+200+100=1600 \\]

Since this is the third customer, they receive a 50% discount.

\\[ 1600 \times \frac{100-50}{100}=800 \\]

Final bill = `800.0`

**Our task:** Calculate the bill and apply the discount to every nth customer.

## **2. Java Solution**

```

import java.util.HashMap;

class Cashier {

    HashMap<Integer, Integer> map;
    int n;
    int discount;
    int count = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {

        this.n = n;
        this.discount = discount;

        map = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            map.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {

        count++;

        double bill = 0;

        for (int i = 0; i < product.length; i++) {

            bill += map.get(product[i]) * amount[i];
        }

        if (count % n == 0) {
            bill = bill * (100 - discount) / 100.0;
        }

        return bill;
    }
}

```

## **3. Explanation of the Solution (How and Why)**

Let's understand the logic step by step.

### **Step 1: Why do we use HashMap?**

We have two arrays:

```
products = [1, 2, 3, 4, 5, 6, 7]

prices = [100, 200, 300, 400, 300, 200, 100]
```

We need to find the price of a product whenever a customer purchases it.

Instead of searching through the `products` array every time, we can store the product ID and its price in a HashMap.

```
HashMap<Integer, Integer> map = new HashMap<>();
```

Now store the product ID as the key and its price as the value.

```
for (int i = 0; i < products.length; i++) {
    map.put(products[i], prices[i]);
}
```

Our HashMap will look like this:

| Key (Product ID) | Value (Price) |
| ---------------- | ------------- |
| 1                | 100           |
| 2                | 200           |
| 3                | 300           |
| 4                | 400           |
| 5                | 300           |
| 6                | 200           |
| 7                | 100           |

**Why HashMap?**

Because we can retrieve the price using the product ID in average \\(O(1)\\) time.

For example:

```
map.get(3); // 300
map.get(5); // 300
```

### **Step 2: Maintain the customer count**

We need to know which customer is currently paying.

```
int count = 0;
```

Every time `getBill()` is called, a new customer is paying.

Therefore:

```
count++;
```

For example, if `n = 3`:

| Customer | Count | Discount? |
| -------- | ----- | --------- |
| 1st      | 1     | No        |
| 2nd      | 2     | No        |
| 3rd      | 3     | Yes       |
| 4th      | 4     | No        |
| 5th      | 5     | No        |
| 6th      | 6     | Yes       |

**Why use count % n == 0?**

Because every multiple of `n` represents a customer eligible for the discount.

```
if (count % n == 0)
```

For `n = 3`:

- `3 % 3 == 0` → Discount
- `6 % 3 == 0` → Discount
- `9 % 3 == 0` → Discount

### **Step 3: Calculate the original bill**

Initially, we create a variable:

```
double bill = 0;
```

Now iterate through the customer's purchased products.

```
for (int i = 0; i < product.length; i++) {

    bill += map.get(product[i]) * amount[i];

}
```

Let's understand this with an example:

```
product = [1, 2]
amount  = [1, 2]
```

Our HashMap contains:

```
1 -> 100
2 -> 200
```

Iteration:

| i | Product | Price | Amount | Total |
| - | ------- | ----- | ------ | ----- |
| 0 | 1       | 100   | 1      | 100   |
| 1 | 2       | 200   | 2      | 400   |

Therefore:

\\[ bill = 100 + 400 = 500 \\]

### **Step 4: Apply the discount**

Now check whether the current customer is eligible.

```
if (count % n == 0) {
    bill = bill * (100 - discount) / 100.0;
}
```

Let's understand why we use this formula.

Suppose:

```
bill = 1600
discount = 50
```

The customer receives a 50% discount.

First, calculate the remaining percentage:

\\[ 100-50=50 \\]

Then calculate the final bill:

\\[ 1600 \times \frac{50}{100}=800 \\]

**Why use&#x20;**`100.0`**&#x20;instead of&#x20;**`100`**?**

Because we are calculating a `double` value.

Using `100.0` ensures floating-point division and preserves decimal values.

Finally:

```
return bill;
```

## **4. Dry Run**

Let's take:

```
n = 3
discount = 50
```

Suppose the following customers arrive:

| Customer | Original Bill | Count | Discount  | Final Bill |
| -------- | ------------- | ----- | --------- | ---------- |
| 1        | 500           | 1     | No        | 500        |
| 2        | 4000          | 2     | No        | 4000       |
| 3        | 1600          | 3     | Yes (50%) | 800        |
| 4        | 4000          | 4     | No        | 4000       |
| 5        | 4000          | 5     | No        | 4000       |
| 6        | 14700         | 6     | Yes (50%) | 7350       |
| 7        | 2500          | 7     | No        | 2500       |

Output:

```
[500.0, 4000.0, 800.0, 4000.0, 4000.0, 7350.0, 2500.0]
```

## **5. Complexity Analysis**

Let:

- `P` = Number of products available in the supermarket.
- `K` = Number of products purchased by a customer.

| Operation                       | Time Complexity |
| ------------------------------- | --------------- |
| Creating HashMap                | O(P)            |
| Calculating one customer's bill | O(K)            |
| Applying discount               | O(1)            |

**Overall:**

- Time Complexity of Constructor: \\(O(P)\\)
- Time Complexity of `getBill()`: \\(O(K)\\)
- Space Complexity: \\(O(P)\\) for storing product prices.

## **6. Important Interview Points**

**Q1. Why are we using HashMap instead of an array?**

Because we need to retrieve the price using a product ID. HashMap provides average O(1) lookup.

**Q2. Why is&#x20;**`count`**&#x20;declared outside&#x20;**`getBill()`**?**

Because we need to maintain the customer count across multiple method calls. If declared inside `getBill()`, it would reset to zero every time.

**Q3. Why do we use&#x20;**`count % n == 0`**?**

Because every nth customer is eligible for the discount.

**Q4. Why does the method return&#x20;**`double`**?**

Because the discounted bill can contain decimal values.

**Q5. Does the discount apply to every nth customer or only once?**

It applies repeatedly to every nth customer: n, 2n, 3n, and so on.

## **7. Final Approach to Remember**

Remember these three main ideas:

1. **HashMap:** Store product ID and price for fast lookup.
2. **Counter:** Maintain the number of customers across method calls.
3. **Modulo:** Use `count % n == 0` to identify customers eligible for discounts.

The main concept behind this problem is **HashMap + Object State + Modulo**.