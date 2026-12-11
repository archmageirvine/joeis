package irvine.oeis.a221;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborSumImageRank;
import irvine.oeis.triangle.LambdaArray;

/**
 * A221356 T(n,k)=Sum of neighbor maps: log base 2 of the number of nXk binary arrays indicating the locations of corresponding elements equal to the sum mod 2 of their horizontal, diagonal and antidiagonal neighbors in a random 0..1 nXk array.
 * @author Gregory Morse
 */
public class A221356 extends LambdaArray {

  /** Construct the sequence. */
  public A221356() {
    super(1, 1, 1, -1, (n, k) -> NeighborSumImageRank.rank(n, k, Directions.DIAGONAL_ANTIDIAGONAL));
  }
}
