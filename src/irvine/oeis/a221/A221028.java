package irvine.oeis.a221;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborSumImageRank;
import irvine.oeis.triangle.LambdaArray;

/**
 * A221028 T(n,k) = Sum of neighbor maps: log base 2 of the number of n X k binary arrays indicating the locations of corresponding elements equal to the sum mod 2 of their horizontal, vertical and antidiagonal neighbors in a random 0..1 n X k array.
 * @author Gregory Morse
 */
public class A221028 extends LambdaArray {

  /** Construct the sequence. */
  public A221028() {
    super(1, 1, 1, -1, (n, k) -> NeighborSumImageRank.rank(n, k, Directions.VERTICAL_ANTIDIAGONAL));
  }
}
