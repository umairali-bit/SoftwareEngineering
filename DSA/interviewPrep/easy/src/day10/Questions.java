package day10;

public class Questions {

    /*
1. What is the difference between ArrayList and LinkedList?
2. How does each store its elements internally?
3. Which would you choose if your application frequently retrieves elements by index, and why?
4. What is the time complexity of get(index) for each collection?

Arraylist is implemented in an expandable array
LinkedList is implemented as a doubly linked list

Arraylist uses dynamic - resizable array to store the elements
Linked list uses nodes (doubly linked list) to store the elements

I would choose ArrayList because data retireval is faster in ArrayList O(1). LinkedList requires traversal
find and retrieve an element O(n).


/*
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


TP = 80, FP 20, TN 880, FN 20
precision = 80
recall = 80
accuracy = 96%



     */
/*
Spring boot:

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @GetMapping("/{id}")
    public Account getAccount(@PathVariable Long id) {
        return accountService.findById(id);
    }
}

Assume accountService is properly injected and throws an AccountNotFoundException extending RuntimeException when an account does not exist.

Interview questions:
1. What is the purpose of @PathVariable?
2. Which HTTP status code should be returned when an account does not exist?
3. What is the purpose of @RestControllerAdvice?
4. How would you use @ExceptionHandler to handle AccountNotFoundException globally

1. The purpose of PathVariable is to add the account ID in the URL.
2. 404
3. it is used for global exception handling accross the entire rest api
4. I would define a runtime exception so the service layer can throw it.
then i would create a global exception handler class annotated by @RestControllerAdvice
I would then ctach it using @Excpetionhandler





 */








}
