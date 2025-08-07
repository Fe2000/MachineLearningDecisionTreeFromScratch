import java.util.ArrayList;

public class UANode {

	private String name;
	private int index;
	private ArrayList<UANode> child;
	private String pick;
	
	
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getIndex() {
		return index;
	}
	public void setIndex(int index) {
		this.index = index;
	}
	public ArrayList<UANode> getChild() {
		return child;
	}
	public void setChild(ArrayList<UANode> child) {
		this.child = child;
	}
	public String getPick() {
		return pick;
	}
	public void setPick(String pick) {
		this.pick = pick;
	}
	
}
