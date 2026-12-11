package irvine.oeis.a222;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborSumImageCount;
import irvine.oeis.triangle.LambdaArray;

/**
 * A222448 T(n,k)=Sum of neighbor maps: number of nXk binary arrays indicating the locations of corresponding elements equal to the sum mod 4 of their horizontal, vertical and antidiagonal neighbors in a random 0..3 nXk array.
 * @author Gregory Morse
 */
public class A222448 extends LambdaArray {

  /** Construct the sequence. */
  public A222448() {
    super(1, 1, 1, -1, (n, k) -> NeighborSumImageCount.count(n, k, Directions.VERTICAL_ANTIDIAGONAL, 4));
  }
}
