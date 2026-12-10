import java.math.BigInteger;

class Grains {

    BigInteger grainsOnSquare(final int square) {
        // throw new UnsupportedOperationException("Delete this statement and write your own implementation.");
        if(square < 1 || square > 64){
            throw new IllegalArgumentException("square must be between 1 and 64");
        }
        return BigInteger.ONE.shiftLeft(square - 1);
    }

    BigInteger grainsOnBoard() {
        // throw new UnsupportedOperationException("Delete this statement and write your own implementation.");
        return BigInteger.ONE.shiftLeft(64).subtract(BigInteger.ONE);
    }

}
