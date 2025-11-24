import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**Клас Коментар: (текст, кількість лайків, кількість дизлайків) */
class Comment {
    private String text;
    private int likes;
    private int dislikes;

    public Comment(String text, int likes, int dislikes) {
        this.text = text;
        this.likes = likes;
        this.dislikes = dislikes;
    }

    public String getText() {
        return text;
    }

    public int getLikes() {
        return likes;
    }

    public int getDislikes() {
        return dislikes;
    }

    @Override
    public String toString() {
        return "Comment{" +
                "text='" + text + '\'' +
                ", likes=" + likes +
                ", dislikes=" + dislikes +
                '}';
    }
}

/** Клас Відео: (назва, URL, кількість переглядів, кількість лайків, кількість дизлайків, список коментарів)*/
class Video {
    private String title;
    private String url;
    private long views;
    private int likes;
    private int dislikes;
    private List<Comment> comments; // список коментарів

    public Video(String title, String url, long views, int likes, int dislikes) {
        this.title = title;
        this.url = url;
        this.views = views;
        this.likes = likes;
        this.dislikes = dislikes;
        this.comments = new ArrayList<>();
    }

    public void addComment(Comment c) {
        comments.add(c);
    }

    public String getTitle() {
        return title;
    }

    public String getUrl() {
        return url;
    }

    public long getViews() {
        return views;
    }

    public int getLikes() {
        return likes;
    }

    public int getDislikes() {
        return dislikes;
    }

    public List<Comment> getComments() {
        return comments;
    }

    @Override
    public String toString() {
        return "Video{" +
                "title='" + title + '\'' +
                ", url='" + url + '\'' +
                ", views=" + views +
                ", likes=" + likes +
                ", dislikes=" + dislikes +
                '}';
    }
}

/** Клас Відеоблог: (відеоблогер, список відео)*/
class VideoBlog {
    private String bloggerName;
    private List<Video> videos;

    public VideoBlog(String bloggerName) {
        this.bloggerName = bloggerName;
        this.videos = new ArrayList<>();
    }

    public void addVideo(Video v) {
        videos.add(v);
    }

    public String getBloggerName() {
        return bloggerName;
    }

    public List<Video> getVideos() {
        return videos;
    }
}

/** Клас з реалізацією трьох задач.*/
class VideoBlogTasks {

    /**1) Знайти загальну сумарну кількість переглядів усіх відео разом. Використовуємо НЕТИПІЗОВАНИЙ ітератор (Iterator без <Video>).*/
    public static long totalViewsUsingRawIterator(VideoBlog blog) {
        long sum = 0;

        // нетипізований ітератор
        Iterator it = blog.getVideos().iterator();
        while (it.hasNext()) {
            Video v = (Video) it.next(); // потрібне явне приведення типу
            sum += v.getViews();
        }

        return sum;
    }

    /** 2) Визначити, чи є коментар, що набрав лайків більше, ніж відео, до якого він дописаний. Використовуємо ТИПІЗОВАНІ ітератори.*/
    public static boolean hasCommentWithMoreLikesThanVideo(VideoBlog blog) {
        // типізований ітератор для відео
        Iterator<Video> videoIterator = blog.getVideos().iterator();

        while (videoIterator.hasNext()) {
            Video video = videoIterator.next();
            int videoLikes = video.getLikes();

            // типізований ітератор для коментарів до поточного відео
            Iterator<Comment> commentIterator = video.getComments().iterator();
            while (commentIterator.hasNext()) {
                Comment c = commentIterator.next();
                if (c.getLikes() > videoLikes) {
                    return true; // знайшли потрібний коментар
                }
            }
        }

        return false; // такого коментаря немає
    }

    /** 3) Визначити відео, що набрало найбільшу кількість дизлайків. Якщо таких відео декілька – повернути їх список. Якщо немає жодного відео – повернути порожній список. Тут використовуємо ТИПІЗОВАНИЙ цикл for-each.*/
    public static List<Video> mostDislikedVideos(VideoBlog blog) {
        List<Video> result = new ArrayList<>();
        int maxDislikes = -1;

        // типізований for-each
        for (Video v : blog.getVideos()) {
            int d = v.getDislikes();

            if (d > maxDislikes) {
                maxDislikes = d;
                result.clear();
                result.add(v);
            } else if (d == maxDislikes && maxDislikes >= 0) {
                result.add(v);
            }
        }

        // якщо відео не було – maxDislikes залишиться -1,
        // result тоді й так порожній
        return result;
    }
}

/** Демонстрація роботи.*/
public class Main {
    public static void main(String[] args) {
        // Створюємо відеоблог
        VideoBlog blog = new VideoBlog("Andrii Channel");

        // Створюємо відео
        Video v1 = new Video("Java Collections", "https://example.com/java", 1500, 120, 10);
        v1.addComment(new Comment("Cool video!", 50, 1));
        v1.addComment(new Comment("Super helpful!", 130, 2)); // лайків більше, ніж у відео (120)

        Video v2 = new Video("Spring Boot", "https://example.com/spring", 2000, 200, 30);
        v2.addComment(new Comment("Too fast", 5, 10));

        Video v3 = new Video("Design Patterns", "https://example.com/patterns", 800, 70, 30);

        blog.addVideo(v1);
        blog.addVideo(v2);
        blog.addVideo(v3);

        // 1) Загальна кількість переглядів (нетипізований ітератор)
        long totalViews = VideoBlogTasks.totalViewsUsingRawIterator(blog);
        System.out.println("Загальна кількість переглядів: " + totalViews);

        // 2) Чи є коментар з лайків більше, ніж у відео (типізовані ітератори)
        boolean hasCommentMoreLikes =
                VideoBlogTasks.hasCommentWithMoreLikesThanVideo(blog);
        System.out.println("Є коментар з лайків більше, ніж у відео: " + hasCommentMoreLikes);

        // 3) Відео з найбільшою кількістю дизлайків (for-each)
        List<Video> mostDisliked = VideoBlogTasks.mostDislikedVideos(blog);
        System.out.println("Відео з найбільшою кількістю дизлайків:");
        for (Video v : mostDisliked) {
            System.out.println(" - " + v.getTitle() + " (дизлайків: " + v.getDislikes() + ")");
        }
    }
}
