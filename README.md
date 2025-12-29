[Question 1] What function roughly fits that graph?
The function that roughly fits the graph is f(n) = n^3 for flood and f(n) = n^2 for flood1

[Question 2] What is the time complexity of your flood() function based on analyzing its code? Answer the question in your write-up and write the complexity as a line of comment in your code above the function.
The time complexity of the flood function is 0(n^3) because:
1. 0(n) iterations for do-while loop
2. 0(n) iterations for first inner-loop
3. 0(n) iterations for second inner-loop
4. 0(n) for .contains operation in linked-list
5. 0(n) for creating a HashMap
   6.0(n) for .contains method

[Question 3] Does your analysis match up with what you see in the graph?
If not, double check your analysis.
I believe my analysis matches up with what I saw in the graph because the graph matches the equation f(n) n^3 where x > 0.

[Question 4] What data structures did you use (linked lists, arrays…) ? Is the time complexity of your flood function the best it can be or can you do better? Why?
I used HashMaps and LinkedLists because I believe these are the fastest methods to complete these tasks. I believe this is because insertion, deletion, and contains allows for liked lists to perform faster than array lists because when using multiple accounts of .add and .contains, linkedlists are faster.

[Question 5] What is the time complexity of your alternative implementation? Comment the function with its time complexity in your code and write down the time complexity in your write-up.
The time complexity for the equation flood1 is 0(n^2) because:
1. 0(n) iterations for while loop
2. 0(n) iterations of inner loop
3. 0(n) creating a HashSet
4. 0(n) creating a queue
   The time complexity is n^2 which matches the graph's equation of f(n) = n^2, where x > 0