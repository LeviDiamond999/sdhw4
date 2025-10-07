import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public class App {
    public static void main(String[] args) {
    //Don't let the size of this scare you! no matter how big an array is, it all works the same!
    int[] myArray = {10,3,295,38,20,3,4,267,2445,10,5566,87,93,17,10,2,87,267,3176,3,82};
    //you cannot use the array util. Do this one by hand :(

    Arrays.sort(myArray);
    List<Integer> list1 = new ArrayList<Integer>();
    for(int i = 0; i < myArray.length ;i++){
        int counter = 1;
        for(int k = i+1; k < myArray.length ;k++){
            if(myArray[i] == myArray[k]) {
                counter++;
                if(!list1.contains(myArray[i])){
                    list1.add (myArray[i]);
                }
            }
        }
            
        if(counter > 1)
        {
            System.out.println(myArray[i]);
            System.out.println(counter);
        }
    }
    System.out.println(list1);


    }

}

