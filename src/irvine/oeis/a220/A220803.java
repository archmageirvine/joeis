package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborSumImageCount;

/**
 * A220803 Sum of neighbor maps: number of nX4 binary arrays indicating the locations of corresponding elements equal to the sum mod 4 of their horizontal and vertical neighbors in a random 0..3 nX4 array.
 * @author Gregory Morse
 */
public class A220803 extends LambdaSequence {

  /** Construct the sequence. */
  public A220803() {
    super(1, n -> NeighborSumImageCount.count(Math.toIntExact(n), 4, Directions.VERTICAL, 4));
  }
}
