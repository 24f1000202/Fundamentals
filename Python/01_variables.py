#1. assigning a values to variables 

#assigning values separately to variables
student_name = "Yash"
student_age = 21
student_grade = 9.52
student_height = 5.11
is_student_passed = True

print("Student Name:", student_name)
print("Student Age:", student_age)
print("Student Grade:", student_grade)
print("Student Height:", student_height)
print("Is Student Passed:", is_student_passed)

# efficient way to assign values to multiple variables in a single line and print them
student_name, student_age, student_grade, student_height, is_student_passed = "Yash", 21, 9.52, 5.11, True

# f-string formats the output in one neat line; print() with commas also works for mixed types
print(f"\nStudent Name: {student_name}\nStudent Age: {student_age}\nStudent Grade: {student_grade}\nStudent Height: {student_height}\nIs Student Passed: {is_student_passed}")
#in both the cases we get same output 

#2. checking the type and identity of the variables
# id belongs to the object, not the variable so two names can point to the same object and an id can be reused after the object is freed
print(type(student_name), id(student_name))
print(type(student_age), id(student_age))
print(type(student_grade), id(student_grade))
print(type(is_student_passed), id(is_student_passed))

#3. when we ressigne a new value(diff dtype) to the variable, the data type and id of varibale will change automatically
student_name = 100
print(type(student_name), id(student_name))

#4. swapping without using a temporary variable
first = "left"
second = "right"
first, second = second, first
print(first, second)

#5. variable names are case sensitive
city = "Mumbai"
City = "Pune"
print(city, City)

#6. same small integers are stored in the same memory location so they have the same id
# small ints (-5 to 256) are cached at startup so both names share one object
m = 10
n = 10
print(id(m) == id(n)) #true

# 1000 is not cached still both names shares one object because they are assigned the same value at the same time but if we assign them separately they will have different ids
x=1000
y=1000
print(id(x) == id(y)) # (true) for large integers they are stored in different memory locations

m = int("1000")
n = int("1000")
print(id(m) == id(n)) #false, here we are creating two different objects with the same value so they have different ids

p = int("10")
q = int("10")
print(id(p) == id(q)) #true,number 10 is cached so both names share one object

#7. Name rules:
#2nd_place = "silver" #starting with decimal number is not allowed
# my name = "Yash" #blank spaces are not allowed in variable names
# class = "AI" #reserved keywords are not allowed
# my-name = "Yash" #hyphens are not allowed in variable names

#outputs 
'''
Student Age: 21
Student Grade: 9.52
Student Height: 5.11
Is Student Passed: True

Student Name: Yash
Student Age: 21
Student Grade: 9.52
Student Height: 5.11
Is Student Passed: True
<class 'str'> 4345884816
<class 'int'> 4357954184
<class 'float'> 4344509104
<class 'bool'> 4357688824
<class 'int'> 4357956712
right left
Mumbai Pune
True
True
False
True
'''
