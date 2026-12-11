package irvine.oeis.a222;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborSumImageCount;
import irvine.oeis.triangle.LambdaArray;

/**
 * A222935 T(n,k)=Sum of neighbor maps: number of nXk binary arrays indicating the locations of corresponding elements equal to the sum mod 4 of their horizontal and antidiagonal neighbors in a random 0..3 nXk array.
 * @author Gregory Morse
 */
public class A222935 extends LambdaArray {

  /** Construct the sequence. */
  public A222935() {
    super(1, 1, 1, -1, (n, k) -> NeighborSumImageCount.count(n, k, Directions.HORIZONTAL_ANTIDIAGONAL, 4));
  }
}
