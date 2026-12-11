package irvine.oeis.a222;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborSumImageCount;

/**
 * A222938 Sum of neighbor maps: number of 4Xn binary arrays indicating the locations of corresponding elements equal to the sum mod 4 of their horizontal and antidiagonal neighbors in a random 0..3 4Xn array.
 * @author Gregory Morse
 */
public class A222938 extends LambdaSequence {

  /** Construct the sequence. */
  public A222938() {
    super(1, n -> NeighborSumImageCount.count(4, Math.toIntExact(n), Directions.HORIZONTAL_ANTIDIAGONAL, 4));
  }
}
