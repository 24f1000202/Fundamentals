# 03_data_types.py

#1. integers
a = 17 #assign
b = 5
print(a + b, a - b, a * b, a ** b) #normal operators
print(a / b) #division operator returns float eg. 3.4
print(a // b) #floor division eg. 3
print(a % b) #modulus operator eg. 2
print(-7 // 2) #floor division with negative numbers eg. -4
population = 1_000_000 #underscore for readability,if we place the underscore at the start or end of the number it will throw a syntax error
# population = 1_000_000_ (this will throw a syntax error)
print(population)


#2. strings
language = "Python"
print(language[0], language[-1], language[0:3], language[::-1]) #indexing and slicing
print(language.upper(), language.lower(), len(language)) #case conversion and length
print("  hello  ".strip()) #remove whitespace in a string
print("a,b,c".split(",")) #split string and convert them to list
print("-".join(["a", "b"])) #join list with separator
print("hello".replace("l", "L")) #replace substring from main string

student_name = "Yash"
score = 9.5234
print(f"{student_name} scored {score:.2f}") #formatting the float to 2 decimal places
print(f"{1234567:,}") #formatting the integer with commas as thousands separator

# error case
# language[0] = "J" # this will throw a TypeError because strings are immutable


#3. booleans
print(True + True) #this will print 2 because true is treated as 1 and false as 0 in arithmetic operations
print(bool(0), bool(""), bool([]), bool(None)) #this will print False False False False
print(bool(1), bool("a"), bool([0])) #this will print True True True
print(True and False, True or False, not True) #basically works like logical operators in math


#4. lists 
fruits = ["apple", "banana", "cherry"] # creating a list
print(fruits[0], fruits[-1], fruits[0:2]) #indexing and slicing eg apple is on index 0 in the given list
fruits.append("mango") #add an item to the end of the list
fruits.insert(1, "kiwi") #insert an item at a specific index
fruits.remove("banana") #remove an item from the list
last_fruit = fruits.pop() #remove and return the last item from the list
print(fruits, last_fruit)

#alias vs copy ()
original = [1, 2, 3] # creates a list named original with three elements
alias = original  # creates another variable alias that refers to the same list
real_copy = original.copy() # creates a separate copy of the original list
alias.append(4)  # adds 4 to the list using alias
print(original, real_copy)  # prints the modified original and unchanged copy


#5 tuples
point = (3, 4)  # creates a tuple with two values
x, y = point  # assigns tuple values to separate variables
print(x, y) # prints both values
print(type((5,)), type((5))) # shows that a single value tuple needs a comma

# point[0] = 9 # tuples cannot be changed after creation


#6 sets

colors = {"red", "green", "red"}  # creates a set and automatically removes duplicate values
colors.add("blue")   # adds a new color to the set
colors.discard("pink") # removes pink if it exists without giving an error
print(colors)  # prints all unique colors

set_a = {1, 2, 3}  # creates the first set
set_b = {3, 4, 5}  # creates the second set
print(set_a | set_b, set_a & set_b, set_a - set_b)  # shows union intersection and difference of sets
print(type({}), type(set()))  # shows that an empty dictionary and an empty set are different

# colors[0]  # sets do not support indexing


#7 dictionaries
student = {"name": "Yash", "age": 21}  # creates a dictionary with student details
print(student["name"]) # gets the student's name
print(student.get("grade", "N/A"))  # gets the grade or shows N/A if it is missing

student["grade"] = 9.5  # adds a new grade to the dictionary
student["age"] = 22 # updates the student's age
del student["grade"] # removes the grade from the dictionary

for key, value in student.items():     # goes through each key and value in the dictionary
    print(key, value)   # prints each key with its value

# student["grade"]                     # gives an error because the grade was deleted
# {[1, 2]: "x"}                        # lists cannot be used as dictionary keys

'''
outputs:
22 12 85 1419857
3.4
3
2
-4
1000000
P n Pyt nohtyP
PYTHON python 6
hello
['a', 'b', 'c']
a-b
heLLo
Yash scored 9.52
1,234,567
2
False False False False
True True True
False True False
apple cherry ['apple', 'banana']
['apple', 'kiwi', 'cherry'] mango
[1, 2, 3, 4] [1, 2, 3]
3 4
<class 'tuple'> <class 'int'>
{'red', 'blue', 'green'}
{1, 2, 3, 4, 5} {3} {1, 2}
<class 'dict'> <class 'set'>
Yash
N/A
name Yash
age 22

'''