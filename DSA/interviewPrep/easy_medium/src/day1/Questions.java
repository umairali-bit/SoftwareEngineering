package day1;

public class Questions {
    /*
    Consider the following code:
    Map<Integer, String> employees = new HashMap<>();

        employees.put(101, "John");
        employees.put(102, "David");
        employees.put(101, "Alex");

        System.out.println(employees.get(101));
        System.out.println(employees.size());

        1. What is a HashMap, and how does it store data?
        2. What is the output of the above code, and why?
        3. What is a hash collision, and how does Java's HashMap handle it?
        4. What is the average time complexity of put() and get()?


        1. HashMap is a data structures that stores the data in key value pairs.
        2. Since hashmap does not allow duplicate keys. The output of the code is going to be Alex, 2
        3. it handles it through hashcode()
        4. the average time complexity is O(1) - constant

        LLM - A HashMap stores data in key-value pairs using an internal array of buckets.
        It uses hashing to determine the bucket location and equals() to compare keys.

        A hash collision occurs when different keys map to the same bucket. Java handles collisions using
        linked lists and, under certain conditions, red-black trees.

        The average time complexity of get() and put() is O(1), assuming a good hash distribution.



        AI: Topic: Overfitting and underfitting

            A bank trains two machine learning models to predict whether customers will default on
            their loans.
            Dataset	Model A	Model B
            Training accuracy	99%	60%
            Testing accuracy	65%	58%
            1. Which model is experiencing overfitting, and why?
            2. Which model is experiencing underfitting, and why?
            3. Explain two techniques to reduce overfitting.
            4. Explain two techniques to reduce underfitting.


            1. model A is experiencing overfitting because it learned from training data but unseen testing data
            is not resulting well
            2. Model B is experiencing underfitting because it didnt learn enough from the training data.
            3. TO reduce overfitting, add more training data, apply regularization.
            4. to reduce underfitting, increase model complexity, reduce regularization.



     SpringBoot: public interface PaymentService {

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

                Interview questions:
                1. What happens when the Spring Boot application starts, and why?
                2. How would you use @Primary to resolve this problem?
                3. How would you use @Qualifier to resolve this problem?
                4. What is the difference between @Primary and @Qualifier?


                1. When springboot application starts it scans for @service annotation and creates singleton
                bean for those classes. It will then throw a NoUniqureBeanDeficition exception because there is
                ambigutiy in classes.

                2. I would use @Primary because it will globally make that particular class implement its funcationaliuty

                3. A qualifier would internally fix this problem.

                4. primary is used gloablly, qualifier is used internally limited. Qualifer takes precendece over primary


LLM: When the Spring Boot application starts, Spring performs component scanning and registers both
service implementations as singleton beans by default.

Since both beans implement the PaymentService interface, Spring encounters ambiguity during
dependency injection, resulting in a NoUniqueBeanDefinitionException.

To resolve this issue, I can use @Primary on one of the implementations to make it the
preferred default bean.

Alternatively, I can use @Qualifier at the injection point to explicitly specify which
 bean should be injected.

The main difference is that @Primary defines a default preference, whereas @Qualifier
provides more specific control over dependency injection. A qualifier can select a different bean
even when another bean is marked as primary.






     */
}
