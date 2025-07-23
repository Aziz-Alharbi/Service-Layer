package com.example.exerciseday24.Service;

import com.example.exerciseday24.Model.NewsArticle;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Service
public class NewsArticleService {


    //Endpoints:
    //1. Get all NewsArticles.
    //2. Add a NewsArticle.
    //3. Update a NewsArticle.
    //4. Delete a NewsArticle.
    //5. Publish NewsArticles.
    //6. Get all Published NewsArticles. 7. Get NewsArticles by Category.


    ArrayList<NewsArticle> articles = new ArrayList<>();


    public ArrayList<NewsArticle> getAll(){

        return articles;
    }


    public void addArticle(NewsArticle article){
        articles.add(article);
    }

    public boolean updateArticle(String id, NewsArticle article){

        for (NewsArticle article1: articles){
            if (article1.getId().equals(id)){
                int index = articles.indexOf(article1);
                articles.set(index, article);
                return true;
            }
        }
        return false;
    }

    public boolean deleteArticle(String id){
        for (NewsArticle article: articles){
            if (article.getId().equals(id)){
                articles.remove(article);
                return true;
            }
        }
        return false;
    }

    public ArrayList<NewsArticle> getCategories(String category){

        ArrayList<NewsArticle> categories = new ArrayList<>();

        for (NewsArticle article1 : articles){
            if(article1.getCategory().equals(category)){
                categories.add(article1);
            }
        }

        return categories;
    }


    public boolean publishArticle(String id){

        for(NewsArticle article : articles){
            if(article.getId().equals(id)){
                article.setPublished(true);
                article.setPublishDate(LocalDate.now());
                return true;
            }

        }
        return false;
    }

    public ArrayList<NewsArticle> getPublishedArticles(){

        ArrayList<NewsArticle> published = new ArrayList<>();

        for (NewsArticle article : articles){
            if (article.isPublished()){
                published.add(article);
            }

        }

        return published;
    }





}
