# Завдання 1
import sys
sys.stdout.reconfigure(encoding='utf-8')

print("Числа від 1 до 10:")

for i in range(1, 11):
    print(i)


# Завдання 2
print("\nОбчислення середнього значення трьох чисел")

a = float(input("Введіть перше число: "))
b = float(input("Введіть друге число: "))
c = float(input("Введіть третє число: "))

average = (a + b + c) / 3

print("Середнє значення:", average)


# Завдання 3
print("\nОбчислення віку")

birth_year = int(input("Введіть ваш рік народження: "))
age = 2026 - birth_year

print("Ваш вік:", age)