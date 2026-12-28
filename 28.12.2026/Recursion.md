**Recursion**

General skeleton for recursion

We need to write 2 functions. One is for general user access and another one is for our purpose which calculates the value
wrapper function
helper function

Wrapper Function:
 This is the public function which the user can use
 This has 3 main parts
     1. arms length: this is the part where we validate things and handle the very small cases
     2. set the environment: if required create an environment suitable for the problem
     3. call the helper: call the helper function --> pass the data, pass the environment (if req), initiate (if req)


Helper Function:
  This function has two main works or parts
    1. base case(s): describe where to stop the recursion
    2. recursive case(s): handle one case and call the recursive function with new parameters



General java style structure
//wrapper function
public static return_type wrapper_function_name (parameters)
{
  //arms length
  //validation
  //check for exception or input validation
  
  //trivia
  //handle the small cases where we know the answers

  //set the environment
  //create the variable or environment if required

  //call helper
  return rec_function_name(parameters, environment(if required), initiae(if required))
}

private static return_type rec_function_namme(parameters)
{
  //base case(s)
  //recursive case(s)
}

