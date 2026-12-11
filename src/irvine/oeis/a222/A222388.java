package irvine.oeis.a222;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborSumImageCount;

/**
 * A222388 Sum of neighbor maps: number of 3Xn binary arrays indicating the locations of corresponding elements equal to the sum mod 3 of their horizontal and antidiagonal neighbors in a random 0..2 3Xn array.
 * @author Gregory Morse
 */
public class A222388 extends LambdaSequence {

  /** Construct the sequence. */
  public A222388() {
    super(1, n -> NeighborSumImageCount.count(3, Math.toIntExact(n), Directions.HORIZONTAL_ANTIDIAGONAL, 3));
  }
}
