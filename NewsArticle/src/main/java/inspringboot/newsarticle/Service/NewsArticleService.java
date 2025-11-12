package inspringboot.newsarticle.Service;

import inspringboot.newsarticle.Model.NewsArticle;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class NewsArticleService {
    ArrayList<NewsArticle> newsArticles = new ArrayList<>();

    public ArrayList<NewsArticle> getNews(){
        return newsArticles ;
    }


    public void addNews(NewsArticle newsArticle){
        newsArticles.add(newsArticle);
    }

    public boolean updateNews(String id , NewsArticle newsArticle){
        for(int i =0 ;i<newsArticles.size();i++){
            if(newsArticles.get(i).getId().equals(id)){
                newsArticles.set(i ,newsArticle );
                return true ;
            }
        }
        return false ;
    }

    public boolean deleteNews(String id){
        for(NewsArticle n : newsArticles){
            if(n.getId().equals(id)){
                newsArticles.remove(n);
                return true ;
            }
        }
        return false ;
    }

    public boolean publish(String id) {
        for (NewsArticle e : newsArticles) {
            if (e.getId().equals(id)) {
                e.setPublished(true);
                return true;
            }
        }
        return false;
    }

    public ArrayList<NewsArticle> getPublished() {
        ArrayList<NewsArticle> result = new ArrayList<>();
        for (NewsArticle e : newsArticles) {
            if (e.isPublished()) {
                result.add(e);
            }
        }
        return result;
    }

    public ArrayList<NewsArticle> getByCategory(String category) {
        ArrayList<NewsArticle> result = new ArrayList<>();
        for (NewsArticle e : newsArticles) {
            if (e.getCategory().equalsIgnoreCase(category)) {
                result.add(e);
            }
        }
        return result;
    }




}
