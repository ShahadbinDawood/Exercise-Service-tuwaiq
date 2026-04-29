package com.example.exerciseservice.servieses;

import com.example.exerciseservice.Model.NewsArticle;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;

@Service
public class NewsArticleServices {

    ArrayList<NewsArticle> newsArticles = new ArrayList<>();

    public ArrayList<NewsArticle> getNewsArticles(){
        return newsArticles ;
    }
    public boolean addNewsArticles(NewsArticle newsArticle){
        for (NewsArticle n :newsArticles){
            if(n.getID().equals(newsArticle.getID())){
                return false;
            }
        }
        newsArticles.add(newsArticle);
        return true;
    }
    public boolean updateNewsArticles (String id , NewsArticle newsArticle){
        for (int i = 0; i <newsArticles.size() ; i++) {
            if (newsArticles.get(i).getID().equals(id)){
                newsArticles.set(i,newsArticle);
                return true;
            }

        }
        return false;
    }

    public boolean deleteNewsArticles (String id ){
        for (NewsArticle n : newsArticles){
            if(n.getID().equals(id)){
                newsArticles.remove(n);
                return true;
            }
        }return false;
    }
    public boolean PublishNewsArticles(String id ){
        for (NewsArticle n : newsArticles){
            if(n.getID().equals(id)) {
                n.setPublished(true);
                n.setPublishDate(new Date());
                return true;
            }
        }return false;
    }

    public ArrayList<NewsArticle> PublishedNewsArticles (){
        ArrayList<NewsArticle> published = new ArrayList<>();
        for(NewsArticle n :newsArticles){
            if (n.isPublished()){
                published.add(n);
            }
        }
        return published;
    }
    public  ArrayList<NewsArticle>  NewsArticlesCategory(String category){
        ArrayList<NewsArticle> categoryNews = new ArrayList<>();
        for(NewsArticle n :newsArticles){
            if (n.getCategory().equals(category)){
                categoryNews.add(n);
            }
        }
        return categoryNews;
    }
}
