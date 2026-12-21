# 07_error_handling.py

#1. try except
#python jumps out of the try block at the first error so the next line never runs
#the except block handles it and the program carries on normally
try:
    result = 10 / 0
    print("this line is skipped")
except ZeroDivisionError:
    print("cannot divide by zero")

#as gives a name to the error so we can read the message python created
#this is useful because the message says exactly what went wrong
try:
    int("abc")
except ValueError as error:
    print("conversion failed:", error)

#different mistakes need different handling so we stack except blocks
#python checks them from top to bottom and runs only the first match
try:
    print(undefined_variable)
except ValueError:
    print("value error handler")
except NameError:
    print("name error handler ran")


#2. else and finally
#else runs only when try finished without an error and finally runs every time
#the prints show which blocks ran for a good input and for a bad one
def safe_divide(a, b):
    try:
        answer = a / b
    except ZeroDivisionError:
        print("except ran")
    else:
        print("else ran with answer", answer)
    finally:
        print("finally ran")

safe_divide(10, 2)
print("-")
safe_divide(10, 0)


#3. raise
#raise creates an error ourselves when the input breaks a rule
#the first call works and the second one jumps to the except block
def set_age(age):
    if age < 0:
        raise ValueError("age cannot be negative")
    print("age set to", age)

try:
    set_age(25)
    set_age(-5)
except ValueError as error:
    print("caught:", error)

'''
conceptual undeerstanding:
1.When does else run and when does it not?
it runs only when the try block is executed without any error.if there is an error then else block will not run

2 Why use finally?
if we want to execute a snippet no matter what happens, we write it in finally block

3. What does raise do?
raise crated an error oursleves when the input breaks a rule

output:
cannot divide by zero
conversion failed: invalid literal for int() with base 10: 'abc'
name error handler ran
else ran with answer 5.0
finally ran
-
except ran
finally ran
age set to 25
caught: age cannot be negative
'''