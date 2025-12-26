
def add(a,b):
    return a+b

print(add(2,3))

def fibonacci(n):
    if n==0:
        return 0
    if n==1:
        return 1
    return fibonacci(n-1)+fibonacci(n-2)

print(fibonacci(6))

def greet(name="User"):
    print("Hello",name)

greet()
greet("Rohit")

def sum_all(*args):
    return sum(args)

print(sum_all(1,2,3,4))

def show_details(**kwargs):
    for key, value in kwargs.items():
        print(key, ":", value)

show_details(name="Amit", age=21)