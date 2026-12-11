package irvine.oeis.a222;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborSumImageCount;

/**
 * A222385 Sum of neighbor maps: number of nX6 binary arrays indicating the locations of corresponding elements equal to the sum mod 3 of their horizontal and antidiagonal neighbors in a random 0..2 nX6 array.
 * @author Gregory Morse
 */
public class A222385 extends LambdaSequence {

  /** Construct the sequence. */
  public A222385() {
    super(1, n -> NeighborSumImageCount.count(Math.toIntExact(n), 6, Directions.HORIZONTAL_ANTIDIAGONAL, 3));
  }
}
