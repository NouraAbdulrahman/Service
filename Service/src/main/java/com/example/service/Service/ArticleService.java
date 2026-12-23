package com.example.service.Service;

import com.example.service.Model.Article;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;

@Service
public class ArticleService {
    ArrayList<Article>articles=new ArrayList<>();

    //-----------------GET--------------------------------------------
    public ArrayList<Article>getArticles(){
        return articles;
    }
    //---------------------ADD----------------------------------------
    public void addArticle(Article article){
        articles.add(article);
    }
    //---------------------Update---------------------------------------

    public boolean updateArticle(String ID, Article article) {

        for (int i = 0; i < articles.size(); i++) {

            if (articles.get(i).getID().equals(ID)) {

                articles.set(i, article);
                return true;
            }
        }

        return false;
    }
    //--------------------DELETE-----------------------------------------
        public boolean delete(String ID){
        for (int i=0;i<articles.size();i++){
         if (articles.get(i).equals(ID)){
             articles.remove(i);
             return true;
         }
        }
        return false;
     }



    //----------------------UPDATE---------------------------------------

    public boolean deleteArticle(String ID) {

        for (int i = 0; i < articles.size(); i++) {

            if (articles.get(i).getID().equals(ID)) {

                articles.remove(i);
                return true;
            }
        }

        return false;
    }

    //----------------------PUBLISH ARTICLE---------------------------------------

    public boolean publishArticle(String ID) {

        for (Article a : articles) {

            if (a.getID().equals(ID)) {

                a.setPublished(true);
                a.setPublishDate(LocalDate.now());

                return true;
            }
        }

        return false;
    }

    //----------------------GET PUBLISHED ARTICLES---------------------------------------
    public ArrayList<Article> getPublishedArticles() {

        ArrayList<Article> result = new ArrayList<>();

        for (Article a : articles) {

            if (a.isPublished()) {
                result.add(a);
            }
        }

        return result;
    }

    //----------------------GET ARTICLES BY CATEGORY---------------------------------------

    public ArrayList<Article> getArticlesByCategory(String category) {

        ArrayList<Article> result = new ArrayList<>();

        for (Article a : articles) {

            if (a.getCategory().equalsIgnoreCase(category)) {
                result.add(a);
            }
        }

        return result;
    }
}