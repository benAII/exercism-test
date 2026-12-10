class Darts {
    int score(double xOfDart, double yOfDart) {
        // throw new UnsupportedOperationException("Delete this statement and write your own implementation.");
        double r = Math.pow(xOfDart, 2) + Math.pow(yOfDart, 2);
        if(r <= 1){
            return 10;            
        } else if (r <= Math.pow(5, 2)){
            return 5;
        } else if (r <= Math.pow(10, 2)){
            return 1;
        } else {
            return 0;
        }
    }
}
