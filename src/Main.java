public class Main {
    void main() {
        int[] arr = {1, 2, 3, 4, 5, 6};

        int target =7;

        int low = 0;
        int high = arr.length;

//       int mid = (low + high) / 2;
//        while (low < high) {
//
//            int mid = (low + high) / 2;
//
//            if (arr[mid] == target) {
//                System.out.println(target + " is found at position " + mid);
//                break;
//            } else if (target < arr[mid]) {
//                high = mid;
//            } else if (target > arr[mid]) {
//                low = mid;
//            }
//        }

       boolean isfound= Isfound(arr,low,high,target);
       System.out.println(isfound);
    }


    // using recursion
    public boolean Isfound(int[] arr, int low, int high, int target){

        try {
            if (low > high) {
                return false;
            }

            int mid = (low + high) / 2;

            if(mid>= arr.length){
                 return false;
            }
            if (arr[mid] == target) {
                return true;
            } else if (target < arr[mid]) {
                return Isfound(arr, low, mid - 1, target);
            } else {
                return Isfound(arr, mid + 1, high, target);
            }
        }
        catch (Exception e){
            throw e;
        }
    }
}
