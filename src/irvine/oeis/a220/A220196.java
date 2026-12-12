package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborSumImageRank;
import irvine.oeis.triangle.LambdaArray;

/**
 * A220196 T(n,k) = Sum of neighbor maps: log base 2 of the number of n X k binary arrays indicating the locations of corresponding elements equal to the sum mod 2 of their horizontal and vertical neighbors in a random 0..1 n X k array.
 * @author Gregory Morse
 */
public class A220196 extends LambdaArray {

  /** Construct the sequence. */
  public A220196() {
    super(1, 1, 1, -1, (n, k) -> NeighborSumImageRank.rank(n, k, Directions.VERTICAL));
  }
}
