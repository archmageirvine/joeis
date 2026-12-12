package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborSumImageCount;
import irvine.oeis.triangle.LambdaArray;

/**
 * A220177 T(n,k)=Sum of neighbor maps: number of nXk binary arrays indicating the locations of corresponding elements equal to the sum mod 3 of their horizontal, vertical and antidiagonal neighbors in a random 0..2 nXk array.
 * @author Gregory Morse
 */
public class A220177 extends LambdaArray {

  /** Construct the sequence. */
  public A220177() {
    super(1, 1, 1, -1, (n, k) -> NeighborSumImageCount.count(n, k, Directions.VERTICAL_ANTIDIAGONAL, 3));
  }
}
