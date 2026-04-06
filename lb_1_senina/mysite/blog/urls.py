from django.urls import path
from . import views

urlpatterns = [
    path('', views.article_list, name='article_list'),
    path('categories/', views.category_list, name='categories'),
    path('delete-comment/<int:comment_id>/', views.delete_comment, name='delete_comment'),
]