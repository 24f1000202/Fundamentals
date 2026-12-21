# 06_functions.py

#1. parameters and arguments
#def creates a function and the name inside the brackets is a parameter which acts as a placeholder for a value
#the function does nothing until we call it and pass a real value which is called an argument
def greet(name):
    print("hello", name)

greet("yash")

#arguments are matched to parameters by position so the order matters here
#swapping the values still runs without any error but the meaning of the output becomes wrong
def show_student(name, age):
    print(name, "is", age, "years old")

show_student("yash", 21)
show_student(21, "yash")

#keyword arguments name the parameter directly so the order no longer matters
#this makes the call easier to read especially when a function has many parameters
show_student(age=21, name="yaash")

#a default value is used when the caller does not pass that argument
#parameters with defaults must come after the ones without defaults otherwise python raises a syntaxerror
def power(base, exponent=2):
    print(base ** exponent)

power(5)
power(5, 3)

#a list used as a default value is created only once when the function is defined and not on every call
#this means the same list is shared between calls and the items from earlier calls are still there
def add_item_wrong(item, items=[]):
    items.append(item)
    print(items)

add_item_wrong("a")
add_item_wrong("b")

#the safe pattern is to use none as the default and create a fresh list inside the function
#now every call without a list starts with its own empty list
def add_item_safe(item, items=None):
    if items is None:
        items = []
    items.append(item)
    print(items)

add_item_safe("a")
add_item_safe("b")


#2. return
#return sends a value back to the caller so we can store it and use it later in the program
#print only shows something on the screen while return actually hands the value over
def add(a, b):
    return a + b

total = add(3, 4)
print(total)

#a function with no return statement gives back none automatically
#this is a common mistake when someone stores the result of a function that only prints
def say_hi():
    print("hi")

value = say_hi()
print(value)

#return ends the function immediately so the lines below it in that path never run
#this lets us use an early exit and skip the else block completely
def check_age(age):
    if age >= 18:
        return "adult"
    return "minor"

print(check_age(20), check_age(10))

#python can return many values at once and they come back packed together as a tuple
#unpacking them into separate variables makes the result easy to use
def min_max(numbers):
    return min(numbers), max(numbers)

lowest, highest = min_max([4, 9, 2])
print(lowest, highest)
print(type(min_max([1, 2])))

#a docstring is the text in triple quotes right under the def line and it explains what the function does
#editors and the help function read it so it works as built in documentation
def square(n):
    """returns the square of a number"""
    return n * n

print(square.__doc__)
print(square(6))


#3. args and kwargs
#a single star collects any number of extra positional arguments into a tuple
#this is useful when we do not know in advance how many values will be passed
def add_all(*args):
    print(type(args))
    return sum(args)

print(add_all(1, 2, 3))
print(add_all(10, 20, 30, 40))

#two stars collect extra keyword arguments into a dictionary
#the argument names become the keys and the passed values become the dictionary values
def show_profile(**kwargs):
    print(type(kwargs))
    for key, value in kwargs.items():
        print(key, value)

show_profile(name="yash", age=21, city="mumbai")

#a function can take normal parameters first then args then kwargs in this exact order
#python fills the fixed parameters first and then collects the leftovers into the star parameters
def mixed(title, *args, **kwargs):
    print(title)
    print(args)
    print(kwargs)

mixed("report", 1, 2, 3, author="yash", year=2026)

#the names args and kwargs are only a convention and the stars are what actually matter
#any valid name works after the star but sticking to the convention keeps the code familiar to others
def total_marks(*marks):
    return sum(marks)

print(total_marks(80, 90))

#a star in a function call does the opposite and unpacks a list into separate arguments
#two stars do the same for a dictionary and turn each key into a keyword argument
numbers = [1, 2, 3]
print(add_all(*numbers))

info = {"name": "Yash", "age": 22}
show_student(**info)
#we used ** to unpack the dictionarty

outputs:
'''
hello yash
yash is 21 years old
21 is yash years old
yaash is 21 years old
25
125
['a']
['a', 'b']
['a']
['b']
7
hi
None
adult minor
2 9
<class 'tuple'>
returns the square of a number
36
<class 'tuple'>
6
<class 'tuple'>
100
<class 'dict'>
name yash
age 21
city mumbai
report
(1, 2, 3)
{'author': 'yash', 'year': 2026}
170
<class 'tuple'>
6
Yash is 22 years old
'''