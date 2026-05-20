from django.shortcuts import render, redirect
from .models import Product, Category



def home(request):
    return render(request, 'home.html')


def products(request):
    if request.method == "POST":
        name = request.POST.get('name')
        price = request.POST.get('price')
        category_id = request.POST.get('category')

        category = Category.objects.get(id=category_id)

        Product.objects.create(
            name=name,
            price=price,
            category=category
        )

        return redirect('products')

    products = Product.objects.all()
    categories = Category.objects.all()

    return render(request, 'products.html', {
        'products': products,
        'categories': categories
    })


def delete_product(request, pk):
    product = Product.objects.get(id=pk)
    product.delete()
    return redirect('products')




def edit_product(request, pk):
    product = Product.objects.get(id=pk)
    categories = Category.objects.all()

    if request.method == "POST":
        product.name = request.POST.get('name')
        product.price = request.POST.get('price')

        category_id = request.POST.get('category')
        product.category = Category.objects.get(id=category_id)

        product.save()
        return redirect('products')

    return render(request, 'edit_product.html', {
        'product': product,
        'categories': categories
    })