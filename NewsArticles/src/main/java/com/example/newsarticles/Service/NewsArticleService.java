package com.example.newsarticles.Service;

import com.example.newsarticles.Model.NewsArticle;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

@Service
public class NewsArticleService {

    ArrayList<NewsArticle> articles= new ArrayList<>();

    public ArrayList<NewsArticle> getNewsArticles(){
        return articles;
    }

    public void addArticle(NewsArticle article){
        articles.add(article);
    }

    public boolean updateArticle(String ID, NewsArticle article){
        for (NewsArticle newsArticle:articles){
            if (newsArticle.getID().equals(ID)){
                articles.set(articles.indexOf(newsArticle), article);
                return true;
            }
        }
        return false;
    }
    public boolean deleteArticle(String ID){
        for(NewsArticle newsArticle:articles){
            if (newsArticle.getID().equals(ID)){
                articles.remove(newsArticle);
                return true;
            }
        }
        return false;
    }

    public int publishArticle(String ID){
        for(NewsArticle article:articles){
            if(article.getID().equals(ID)){
                if(article.isPublished()){
                    return 1;
                }
                article.setPublished(true);
                article.setPublishDate(LocalDateTime.now());
                return 2;
            }
        }
        return 3;
    }

    public ArrayList<NewsArticle>getPublishedArticles(){
        ArrayList<NewsArticle>publishedArticles= new ArrayList<>();
        for(NewsArticle article: articles){
            if(article.isPublished()){
                publishedArticles.add(article);
            }
        }
        return publishedArticles;
    }

    public ArrayList<NewsArticle>getByCategory(String category){
        ArrayList<NewsArticle>sameCategoryArticles=new ArrayList<>();
        for (NewsArticle article: articles){
            if (article.getCategory().equals(category)){
                sameCategoryArticles.add(article);
            }
        }
        return sameCategoryArticles;
    }
}
