

### Level 1
#### Count numbers greater than K
    - I have to count numbers those are greater than K value
    - Input Assumption: Group of elements, K value
    - Output Assumption:
        - pattern: Conditional pattern, running counting pattern and iteration pattern
        - Algorithm: For this not have offical DSA Algorithm like BS, Searching or sorting algorithms
        - DS: For output no need DS for this problem
        - Technique: Iterate single loop, edge case: min value empty array or single element of array, for iteration i use for-each loop for enhancement coding style and conditional statement i use ternatory operator
        - Time & Space complexity: Time-O(n) & Space-O(1)
        My plan: 
            - First base case for empty array (optional)
            - one var: it is for result
            - iteration: single that iterate whole array inside that condition present
            - condition: if value greater than given k then result var increament by 1.
            - After iteration completed: return result var
        **What i don't know**: 
            - I don't know i can use streams or any other advance concept for coding style enhancement
            - I can use better patterns or Algorithms etc for optimize time & space complexity or code style enhancement?

#### Count words with length greater than N:
    - Input Assumption: Group of words(format: String element, String, Node) and N value
    - Output Assumption:
        - pattern: conditional counting pattern, iteration pattern and running counting pattern
        - Algorithm: For this not have offical DSA Algorithm like BS, Searching or sorting algorithms
        - DS: For output no need DS for this problem
        - Technique: Iterate single loop, edge case: min value empty array or single element of array, for iteration i use for-each loop for enhancement coding style and conditional statement i use ternatory operator
        - Time & Space complexity: Time-O(n) & Space-O(1) 
        My plan: 
            - If string is there then convert it to array because iteration takes for each char by comparing array elements(words) and string then string takes more iterations
            - First base case for empty array (optional)
            - one var: it is for result
            - iteration: single that iterate whole array inside that condition present
            - condition: if word length(use build-in method) greater than given N then result var increament by 1.
            - After iteration completed: return result var
        **What i don't know**: 
            - I don't know i can use streams or any other advance concept for coding style enhancement
            - I can use better patterns or Algorithms etc for optimize time & space complexity or code style enhancement?

### Level 2
#### Count numbers between L and R:
    - I have to count element between range of L & R, Note: L & R is not index values but it is element values 
    - Input: Group of elements, L & R values, And group of element i think in sorted order why means i have to count elements in range of L & R, so must L <= R
    - Output:
        - pattern: Iteration pattern, Conditional counting pattern, running counting pattern(option: if i not use two pointer)
        - Algorithm: Using Two pointers(Here i don't know two pointer is pattern or technique? so i put in algo)
        - DS: For output no need DS for this problem
        - Technique: Iterate single loop, edge case: min value single element of array(because there are L & R), for iteration i use while loop(i am using two pointers), 
        - Time & Space complexity: Time-O(n) & Space-O(1) 
        My plan: 
            - If L & R both are same then return 1 and array size is 1 and comes between L&R then 1 other wise -1;
            - I create two vars and iterate if l == L and r == R then i stop because both element matches (not index), then i return r-l+1; 
            - Note: i don't know it is in sorted order? and it presents duplicate?
        **What i don't know**: 
            - I don't know i can use streams or any other advance concept for coding style enhancement
            - I can use better patterns or Algorithms etc for optimize time & space complexity or code style enhancement?

