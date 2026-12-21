# 04_type_conversion.py

#1 implicit conversion
whole_number = 7  #an integer value
decimal_number = 2.5  #a float value
result = whole_number + decimal_number  #python turns the int into a float on its own
print(result, type(result))  #the answer is a float

flag = True  #a boolean value
print(flag + 5)  #true counts as 1 so the answer is 6
print(type(10 / 2))  #division always gives a float even when the answer is whole


#2 explicit conversion to int
price_text = "250"  #a number stored as text
price = int(price_text)  #converts the text into an integer
print(price + 50, type(price))  #now maths works on it

print(int(9.99))  #int cuts off the decimal part so we get 9
print(int(-9.99))  #it cuts towards zero so we get negative 9
print(round(9.99))  #round goes to the nearest whole number so we get 10
print(int(True))  #true becomes 1


#3 explicit conversion to float
print(float("3.14"))  #text with a decimal becomes a float
print(float(5))  #a whole number becomes a float


#4 conversion to string
age = 21  #an integer value
print("age is " + str(age))  #str lets us join the number with text
print(str(True))  #a boolean becomes the text true
print(str([1, 2]))  #a list becomes its text version


#5 conversion to boolean
print(bool(0), bool(5))  #zero is false and any other number is true
print(bool(""), bool("hi"))  #empty text is false and text with content is true
print(bool("False"))  #true because the text is not empty even though it says false
print(bool([]), bool([0]))  #empty list is false and a list with anything inside is true


#6 conversion between collections
letters = "hello"  #a plain string
print(list(letters))  #splits the text into single characters
print(tuple([1, 2, 3]))  #list becomes a tuple
print(set([1, 2, 2, 3]))  #list becomes a set so duplicates are removed
print(list({"a": 1, "b": 2}))  #dict to list keeps only the keys

pairs = [("name", "yash"), ("age", 21)]  #a list of key value pairs
print(dict(pairs))  #pairs turn into a dictionary
print(sorted({3, 1, 2}))  #set into a sorted list because sets have no order


#7 number systems and characters
print(int("101", 2))  #reads the text as binary and gives 5
print(bin(5))  #number into binary text
print(hex(255))  #number into hexadecimal text
print(ord("a"))  #character into its number
print(chr(97))  #number back into its character


#8 invalid conversions
#this fails with valueerror because abc is not a number
#int("abc")

#this fails with valueerror because int cannot read decimal text directly
#int("3.7")

print(int(float("3.7")))  #the safe way is to go through float first

#this fails with typeerror because text and number cannot be added
#print("age " + 21)

#this fails with typeerror because none has no number value
#int(None)

'''
outputs:
9.5 <class 'float'>
6
<class 'float'>
300 <class 'int'>
9
-9
10
1
3.14
5.0
age is 21
True
[1, 2]
False True
False True
True
False True
['h', 'e', 'l', 'l', 'o']
(1, 2, 3)
{1, 2, 3}
['a', 'b']
{'name': 'yash', 'age': 21}
[1, 2, 3]
5
0b101
0xff
97
a
3
'''