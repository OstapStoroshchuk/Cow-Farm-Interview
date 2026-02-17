public class Cow {

    private final String id;
    private final String nickname;


    public Cow(String id, String nickname) {
        this.id = id;
        this.nickname = nickname;
    }

    public String getNickname() {
        return nickname;
    }


    @Override
    public String toString() {
        return "Cow{" +
               "id='" + id + '\'' +
               ", nickname='" + nickname + '\'' +
               '}';
    }
}
