import java.util.*;

public class SocialMedia {
    private ArrayList<String> posts;

    public SocialMedia(String filename){
        posts = FileOperator.getStringData(filename);
    }

    public int postsWithLength(int minLength){
        int count = 0;
        for(String post:posts) {
            if(post.length()>=minLength) {
                count++;
            }
        }
        return count;
    }

    public ArrayList<String> postsWithHashtag(String hashtag){
        ArrayList<String> result=new ArrayList<String>();
        for(String post:posts){
            if(post.toLowerCase().indexOf(hashtag.toLowerCase())>=0){
                result.add(post);
            }
        }
        return result;
    }

    public static void main(String[] args){
        SocialMedia s1 = new SocialMedia("sample1.txt");
        System.out.println("=== TESTING SAMPLE1.TXT ===");
        System.out.println("Posts with length 50: " + s1.postsWithLength(50));
        System.out.println("Posts with length 70: " + s1.postsWithLength(70));
        System.out.println("Posts with hashtag Java: " + s1.postsWithHashtag("Java"));

        SocialMedia s2 = new SocialMedia("sample2.txt");
        System.out.println("=== TESTING SAMPLE2.TXT ===");
        System.out.println("Posts with length 80: " + s2.postsWithLength(80));
        System.out.println("Posts with hashtag Marvel: " + s2.postsWithHashtag("Marvel"));
        System.out.println("Posts with hashtag EndgameHype: " + s2.postsWithHashtag("EndgameHype"));
    }
}
