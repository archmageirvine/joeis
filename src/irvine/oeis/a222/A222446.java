package irvine.oeis.a222;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborSumImageCount;

/**
 * A222446 Sum of neighbor maps: number of nX3 binary arrays indicating the locations of corresponding elements equal to the sum mod 4 of their horizontal, vertical and antidiagonal neighbors in a random 0..3 nX3 array.
 * @author Gregory Morse
 */
public class A222446 extends LambdaSequence {

  /** Construct the sequence. */
  public A222446() {
    super(1, n -> NeighborSumImageCount.count(Math.toIntExact(n), 3, Directions.VERTICAL_ANTIDIAGONAL, 4));
  }
}
