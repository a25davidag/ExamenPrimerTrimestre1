public class Main {
    public static void main(String[] args) {
        System.out.println("Buena suerte cracks!");
    }


    public static double getPrice(int num, int age){
        double importeTotal = 0;
        if(age>=35 && age<50){
            int importe = num * 60;
            double descuento = importe * 0.2;
            importeTotal = importe - descuento;
        }else if (age>=50){
            int importe = num * 60;
            double descuento = importe * 0.4;
            importeTotal = importe - descuento;
        }else{
            int importe = num * 60;
            importeTotal = importe;
        }
        return importeTotal;
    }

    public static int getTotalMul(int[] array){
        int total = 1;
        for (int i = 0; i < array.length; i++) {
            total = total * array[i];
        }


        return total;
    }

    public static int[] getEvenArray(int[] array){
        int numPares = 0;

        for (int i = 0; i < array.length; i++) {
            if(array[i] % 2 == 0){
                numPares++;
            }
        }
        int x=0;
        int[] nueva = new int[numPares];
        for (int i = 0; i < array.length; i++) {
            if(array[i] % 2 == 0){
                nueva[x]=array[i];
                x++;
            }
        }
       return nueva;
    }

    public static int[] mergeArrays(int[] array1, int[] array2){
        int[]nuevaArray = new int[array1.length+ array2.length];
        for (int i = 0; i < array1.length; i++) {
            nuevaArray[i]= array1[i];
        }
        for (int i = 0; i < array2.length; i++) {
            nuevaArray[array1.length+i]=array2[i];
        }
       return nuevaArray;
    }

    public static boolean isPrimeMatrix(int[][] matrix){

            for(int i = 0; i < matrix.length; i++){
                for(int j = 0; j < matrix[i].length; j++){

                    int num = matrix[i][j];

                    if(num <= 1){
                        return false;
                    }

                    for(int k = 2; k < num; k++){
                        if(num % k == 0){
                            return false;
                        }
                    }
                }
            }

            return true;
    }

    public static int getMaxInvertedDiagonal(int[][] matrix){

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {

            }
        }
        return 0;
    }

}