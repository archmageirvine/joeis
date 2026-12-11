package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborSumImageCount;

/**
 * A220804 Sum of neighbor maps: number of n X 5 binary arrays indicating the locations of corresponding elements equal to the sum mod 4 of their horizontal and vertical neighbors in a random 0..3 n X 5 array.
 * @author Gregory Morse
 */
public class A220804 extends LambdaSequence {

  /** Construct the sequence. */
  public A220804() {
    super(1, n -> NeighborSumImageCount.count(Math.toIntExact(n), 5, Directions.VERTICAL, 4));
  }
}
