package irvine.oeis.a222;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborSumImageCount;

/**
 * A222937 Sum of neighbor maps: number of 3Xn binary arrays indicating the locations of corresponding elements equal to the sum mod 4 of their horizontal and antidiagonal neighbors in a random 0..3 3Xn array.
 * @author Gregory Morse
 */
public class A222937 extends LambdaSequence {

  /** Construct the sequence. */
  public A222937() {
    super(1, n -> NeighborSumImageCount.count(3, Math.toIntExact(n), Directions.HORIZONTAL_ANTIDIAGONAL, 4));
  }
}
