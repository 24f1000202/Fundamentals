# 05_control_flow.py

#1. if else
marks = 72  #marks scored by a student

#python checks from the top and runs only the first branch that is truee
if marks >= 90:
    print("grade a")
elif marks >= 60:
    print("grade b")
else:
    print("grade c")

#one line version of if else
result = "pass" if marks >= 40 else "fail"
print(result)

#joining conditions with and
age = 20
has_id = True
if age >= 18 and has_id:
    print("allowed to enter")

#chained comparison reads like maths
if 10 <= age <= 25:
    print("age is between 10 and 25")

#empty values count as false so no need to check the length
items = []
if not items:
    print("list is empty")

#an if inside another if
if marks >= 40:
    if marks >= 70:
        print("passed with distinction")
    else:
        print("passed")


#2. for loop
#the loop follows the order of the list and the variable fruit becomes each value during each pass
#this is useful when you want to work with the contents instead of manually tracking positions
fruits = ["apple", "banana", "cherry"]
for fruit in fruits:
    print(fruit)

#range five creates the values from zero to four while the stopping value itself is never included
#the loop uses these generated numbers when we need a fixed number of repetitions
for i in range(5):
    print(i)

#the first value is the starting point and the second value is the stopping point and the third value is the step
#the loop moves from two upward by three at a time and stops before ten
for i in range(2, 10, 3):
    print(i)

#enumerate adds a position number so we do not need to create a separate index counter
#this is useful when both the position and the original value matter
for index, fruit in enumerate(fruits):
    print(index, fruit)

#a string is an ordered collection of characters so this loop visits every character from left to right
#each letter variable contains one character during that pass
for letter in "abc":
    print(letter)

#looping a dictionary directly gives only the keys so items gives the key and value together
#this avoids a second lookup and is the normal way to read both pieces of dictionary information
student = {"name": "yash", "age": 21}
for key, value in student.items():
    print(key, value)

#zip combines values from the lists by position and processes one pair during each pass
#this is useful for matching names with scores but extra values in a longer list will be ignored
names = ["asha", "ravi"]
scores = [90, 80]
for name, score in zip(names, scores):
    print(name, score)

#the outer loop chooses one row and the inner loop runs completely for every outer value
#this creates a table because each row is completed before the outer loop moves to the next row
for row in range(1, 4):
    for col in range(1, 4):
        print(row * col, end=" ")
    print()


#3. while loop
#the loop checks the condition before every pass and stops as soon as the condition becomes false
#it is a good choice when the number of repetitions is not known in advance
count = 1
while count <= 3:
    print(count)
    count += 1  #this moves the counter closer to the stopping condition otherwise the loop would never stop

#the value of number controls how many additions happen and total keeps the result from each pass
#decreasing number is important because it eventually makes the condition false
total = 0
number = 5
while number > 0:
    total += number
    number -= 1
print(total)

#while true deliberately creates a loop that has no automatic stopping condition
#break is the escape point and is especially useful here once the required attempt has been reached
attempts = 0
while True:
    attempts += 1
    if attempts == 3:
        break
print(attempts)


#4. break and continue
#break ends the entire loop immediately instead of letting later values continue through it
#this is useful when the answer has been found or the remaining work is no longer needed
for i in range(1, 10):
    if i == 4:
        break
    print(i)

#continue stops only the current pass and sends control directly to the next value
#it is useful when one case should be ignored without ending the whole loop
for i in range(1, 6):
    if i == 3:
        continue
    print(i)

#break belongs to the loop directly containing it so it leaves the inner loop here
#the outer loop then continues normally and starts another inner loop for the next row
for row in range(3):
    for col in range(3):
        if col == 1:
            break
        print(row, col)


#5. pass
#pass is an explicit placeholder that performs no action and keeps an empty block syntactically valid
#it is useful during development when structure is ready but the implementation is not ready yet
for i in range(3):
    pass

def work_in_progress():
    pass  #this placeholder is intentionally empty because the function will be implemented later

class EmptyClass:
    pass

#an empty block with no pass raises indentationerror


#6. loop else
#the else belongs to the loop and runs when every pass finishes naturally without break ending the loop
#this makes it possible to handle a successful completion after the loop itself finishes
for i in range(3):
    print(i)
else:
    print("loop finished normally")

#break immediately exits the loop and tells python that the loop did not finish normally
#for that reason the loop else is skipped when break is reached
for i in range(3):
    if i == 1:
        break
else:
    print("this will not print")

#this pattern separates finding an item from deciding that no item was found
#the break represents success and the else represents failure to find the target
numbers = [4, 8, 15]
target = 7
for n in numbers:
    if n == target:
        print("found")
        break
else:
    print("not found")

#while loops use the same else rule as for loops
#this else runs because the condition becomes false naturally rather than because break interrupts the loop
tries = 0
while tries < 2:
    tries += 1
else:
    print("while loop finished normally")

'''
outputs:
grade b
pass
allowed to enter
age is between 10 and 25
list is empty
passed with distinction
apple
banana
cherry
0
1
2
3
4
2
5
8
0 apple
1 banana
2 cherry
a
b
c
name yash
age 21
asha 90
ravi 80
1 2 3 
2 4 6 
3 6 9 
1
2
3
15
3
1
2
3
1
2
4
5
0 0
1 0
2 0
0
1
2
loop finished normally
not found
while loop finished normally
'''