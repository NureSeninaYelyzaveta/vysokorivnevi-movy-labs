from django.shortcuts import render, redirect, get_object_or_404
from django.db.models import Count
from .models import Article, Category, Comment


def article_list(request):
    sort = request.GET.get('sort')

    articles = Article.objects.all()

    if sort == 'date':
        articles = articles.order_by('-published_date')
    elif sort == 'comments':
        articles = articles.annotate(
            comment_count=Count('comment')
        ).order_by('-comment_count')

    return render(request, 'blog/list.html', {
        'articles': articles
    })


def category_list(request):
    categories = Category.objects.all()

    return render(request, 'blog/categories.html', {
        'categories': categories
    })


def delete_comment(request, comment_id):
    comment = get_object_or_404(Comment, id=comment_id)
    comment.delete()
    return redirect('article_list')