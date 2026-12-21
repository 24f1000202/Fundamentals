# constants in pythons can change but it is not recommended to change them. Constants are usually defined in uppercase letters.
PI = 3.14159
GRAVITY = 9.8
SPEED_OF_LIGHT = 299792458

print(PI, GRAVITY, SPEED_OF_LIGHT)

# we can change the value of constants 
PI = 3.14
print(PI) #3.14, new value

# example of using constants in a function
RADIUS = 7
area = PI * RADIUS ** 2  # clear, a bare 3.14159 would be a magic number
print(area)

#built in constants in python
print(True, False, None)
# True = 1 (this will throw an error because True is a built-in constant and cannot be reassigned)

# Constants inside a module
import math
print(math.pi, math.e)

# mutable constants are not really constants they can be changed. eg lists
WEEKDAYS_LIST = ["Mon", "Tue", "Wed"]
WEEKDAYS_LIST[0] = "Sun"  # this changes the element in list so its a bad constant 
print(WEEKDAYS_LIST)

WEEKDAYS_TUPLE = ("Mon", "Tue", "Wed")
# WEEKDAYS_TUPLE[0] = "Sun"  # TypeError: tuple does not support item assignment
print(WEEKDAYS_TUPLE)

VOWELS = frozenset("aeiou")
# VOWELS.add("m")  # it will throw an AttributeError because frozenset dont have add method 
print(VOWELS)

# it can be used as a type hint to indicate that a variable should not be reassigned. This is not enforced by the Python interpreter but it can be checked by static type checkers like mypy.
from typing import Final
TAX_RATE: Final = 0.18  # (final gives hint to tools that this variable should not be reassigned)
TAX_RATE = 0.20  #runs fine, an IDE or type checker would warn
print(TAX_RATE)

'''
outputs:

3.14159 9.8 299792458
3.14
153.86
True False None
3.141592653589793 2.718281828459045
['Sun', 'Tue', 'Wed']
('Mon', 'Tue', 'Wed')
frozenset({'o', 'a', 'e', 'i', 'u'})
0.2

'''