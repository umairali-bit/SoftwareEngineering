package day9;

public class Questions {

    /*

    Consider the following code:
    public void readFile() {
    FileReader reader = new FileReader("accounts.txt");
}

1. Why does this code produce a compilation error?
2. What are the two ways to resolve this error?
3. If you create a custom InvalidAccountException extending RuntimeException, will the compiler
    require you to handle it? Why?
4. Explain the difference between throw and throws.

1. the compilation produces an error because the checked exception, fileNotfoundexception is missing.
Compiler needs to make sure whats going to happen is the file cant be found. The exception is niether caught nor declared
in the method signature.

2. we can resolve this error using try catch block inside the method declare it using throws in the method signature.

3. No compiler will not let me handle it becuase InvalidAccountException is an Unchecked exception.

4. throw explicitly throws an error while throw lets us declare an error in the method signature and pass the responsibility
to check the exception to the caller


LLM: The code produces a compilation error because FileReader can throw a checked FileNotFoundException, which is
neither caught nor declared.

We can resolve this by using a try-catch block or declaring the exception using the throws keyword.

Since InvalidAccountException extends RuntimeException, it is an unchecked exception, and the compiler does
not require us to handle or declare it.

The throw keyword explicitly throws an exception, whereas the throws keyword declares that a method may
propagate an exception to its caller.


/*
AI/ML (4 points)
A bank uses a machine learning model to detect fraudulent transactions.

The testing dataset contains 1,000 transactions:
- 100 are actually fraudulent.
- 900 are legitimate.
- The model correctly detects 80 fraudulent transactions.
- The model incorrectly flags 20 legitimate transactions as fraudulent.
Answer the following:
1. What are the True Positives (TP), False Positives (FP), True Negatives (TN) and False Negatives (FN)?
2. Calculate the model's precision.
3. Calculate the model's recall.
4. Calculate the model's accuracy.
Answer independently without looking up the formulas.


TP = 80
FP = 20
TN = 900 - 20 = 880
FN = 20



80% is the precision and 80% percent is the recall.

96 percent is the model accuracy

Metric	Formula
Precision	TP / (TP + FP)
Recall	TP / (TP + FN)
Accuracy	(TP + TN) / Total


     */


    /*

    Spring Boot: @Service
public class OrderService {

    @Transactional
    public void placeOrder(Order order) {

        orderRepository.save(order);

        inventoryService.reduceStock(order);
    }
}

Assume both database operations participate in the same active transaction and any exception propagates to the caller.

Interview questions:
1. What happens if the order is successfully saved, but reduceStock() throws a RuntimeException?
2. What happens if it throws a checked IOException instead? Assume the method declares that exception.
3. How would you configure @Transactional to roll back for checked exceptions?
4. Which ACID property ensures that either both operations succeed or neither operation is committed?

1. The entire transaction will be rolled back.
2. Since @Transactional only rolls back on unchecked exceptions, the transaction will commit,saving the order in the db.
3. well use rollbackfor attribute on the annotation and specify either a targeted exception class or the base
4. atomicity ensures that either both operations succeed or neither operation is committed



     */






}
