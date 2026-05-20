from django.db import models


class Category(models.Model):
    name = models.CharField(max_length=100)

    def __str__(self):
        return self.name

    def create(self):
        self.save()

    def update(self, name):
        self.name = name
        self.save()

    def delete_obj(self):
        self.delete()


class User(models.Model):
    name = models.CharField(max_length=100)
    email = models.EmailField(unique=True)

    def __str__(self):
        return self.name

    def create(self):
        self.save()

    def update(self, name=None, email=None):
        if name:
            self.name = name
        if email:
            self.email = email
        self.save()

    def delete_obj(self):
        self.delete()


class Product(models.Model):
    name = models.CharField(max_length=150)
    price = models.DecimalField(max_digits=10, decimal_places=2)
    category = models.ForeignKey(Category, on_delete=models.CASCADE, related_name='products')

    def __str__(self):
        return self.name

    def create(self):
        self.save()

    def update(self, name=None, price=None, category=None):
        if name:
            self.name = name
        if price:
            self.price = price
        if category:
            self.category = category
        self.save()

    def delete_obj(self):
        self.delete()


class Order(models.Model):
    user = models.ForeignKey(User, on_delete=models.CASCADE, related_name='orders')
    products = models.ManyToManyField(Product)
    created_at = models.DateTimeField(auto_now_add=True)

    def __str__(self):
        return f"Замовлення #{self.id}"

    def create(self):
        self.save()

    def add_product(self, product):
        self.products.add(product)

    def remove_product(self, product):
        self.products.remove(product)

    def delete_obj(self):
        self.delete()


class Review(models.Model):
    user = models.ForeignKey(User, on_delete=models.CASCADE, related_name='reviews')
    product = models.ForeignKey(Product, on_delete=models.CASCADE, related_name='reviews')
    text = models.TextField()
    rating = models.IntegerField()

    def __str__(self):
        return f"Відгук {self.user.name} → {self.product.name}"

    def create(self):
        self.save()

    def update(self, text=None, rating=None):
        if text:
            self.text = text
        if rating:
            self.rating = rating
        self.save()

    def delete_obj(self):
        self.delete()
