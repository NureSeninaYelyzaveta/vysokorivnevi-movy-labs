import json

data = {
    "students": [
        {"name": "Олена", "age": 20, "course": "Бакалавр"},
        {"name": "Іван", "age": 22, "course": "Бакалавр"},
        {"name": "Марія", "age": 21, "course": "Бакалавр"}
    ],
    "university": "Kyiv University",
    "year": 2026
}

with open("students.json", "w", encoding="utf-8") as file:
    json.dump(data, file, ensure_ascii=False, indent=4)

print("JSON-файл успішно створено!")