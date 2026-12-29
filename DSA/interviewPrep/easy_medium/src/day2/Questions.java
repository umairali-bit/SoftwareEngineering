package day2;

public class Questions {

    /*

    Map<Integer, String> employees = new HashMap<>();

employees.put(101, "John");
employees.put(102, "David");
employees.put(101, "Alex");

System.out.println(employees.get(101));
System.out.println(employees.size());


1. What is a HashMap, and how does it store data internally?
2. What will be the output of this code, and why?
3. What is a hash collision, and how does Java's HashMap handle it?
4. What is the average time complexity of put() and get() operations?


1. hashmap is a data structure that store the values in key-value pairs in an array of internal buckets.

2. the output of the code is "Alex" and "2" hashmap doesn't allow duplicates.

3. Hash collision happens when same bucket has different keys. Java handles it using linked list and in
some specific cases, red black tree

4. the average time and space complexity is O(1) constant.


LLM:
A HashMap is a data structure that stores data in key-value pairs using an internal array of buckets.
It uses hashing to determine bucket locations and equals() to compare keys.

The output is Alex and 2 because HashMap does not allow duplicate keys. Inserting an existing key
replaces its previous value.

A hash collision occurs when different keys are mapped to the same bucket. Java handles collisions
using linked lists and, under certain conditions, red-black trees.

The average time complexity of put() and get() is O(1), while the space required to store n entries is O(n).



AI:
A bank trains two machine learning models to predict whether customers will default on their loans.
Dataset	            Model A	    Model B
Training accuracy	99%	        60%
Testing accuracy	65%	        58%

1. Which model is experiencing overfitting, and why?
2. Which model is experiencing underfitting, and why?
3. Explain two techniques to reduce overfitting.
4. Explain two techniques to reduce underfitting.

1. Model A is experiencing overfitting because model did learn from training data but unseen data is not resulting well
2. Model B is experiencing underfitting since training and testing score both are low. It didnt learn enough from traning data
3. Increase regularization, adding more training data
4, decreasing regularization, increasing complexity

SpringBoot:

public interface PaymentService {

    void processPayment();
}

@Service
public class CreditCardPaymentService
        implements PaymentService {

    public void processPayment() {
        System.out.println("Credit card payment");
    }
}

@Service
public class PayPalPaymentService
        implements PaymentService {

    public void processPayment() {
        System.out.println("PayPal payment");
    }
}

@Service
public class OrderService {

    private final PaymentService paymentService;

    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }
}

1. What happens when the Spring Boot application starts, and why?
2. How would you use @Primary to resolve this problem?
3. How would you use @Qualifier to resolve this problem?
4. What is the difference between @Primary and @Qualifier?


1. when application starts spring scans for @Serive annotations and create a singleton bean for them.since creditcard and
payapl are both implemnting payment service, spring going to get confused between the beans and give NoUnique bean exception
2. I would use @Primary to choose a default bean.
3. I would choose @Qualifer to inject more favorable bean explicitly
4. @Primary help us choose the default bean from implementation, @Qualifier has more control over the bean injection
A qualifier can select another bean when a different has been chosen as primary


LLM:
When the Spring Boot application starts, Spring performs component scanning and registers classes
annotated with @Service as singleton beans by default.

Since both implementations implement the PaymentService interface, Spring encounters ambiguity during
dependency injection, resulting in a NoUniqueBeanDefinitionException.

I can resolve this by placing @Primary on one of the implementation classes to make it the preferred
default bean.

Alternatively, I can use @Qualifier on the constructor parameter to explicitly specify which bean
should be injected.

The main difference is that @Primary defines a default preference, whereas @Qualifier provides more
specific control over dependency injection. A qualifier can select a different bean even when another bean is marked as primary.














     */
}
