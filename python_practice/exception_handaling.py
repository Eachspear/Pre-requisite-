# try-except
try:
    num = int("abc")
except ValueError:
    print("Conversion error")

# try-except-else-finally
try:
    x = int("10")
except ValueError:
    print("Error")
else:
    print("Success:", x)
finally:
    print("Done")

# raise exception
def check_age(age):
    if age < 18:
        raise ValueError("Age must be >= 18")

check_age(20)
