public class Member {
    private String memberId;
    private String memberName;

    public Member(String memberId , String memberName){
        this.memberId = memberId;
        this.memberName = memberName;
    }

    public String getMemberId(){
        return memberId;
    }

    public String getMemberName(){
        return memberName;
    }
}
