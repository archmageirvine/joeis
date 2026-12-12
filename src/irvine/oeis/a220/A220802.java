package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborSumImageCount;

/**
 * A220802 Sum of neighbor maps: number of nX3 binary arrays indicating the locations of corresponding elements equal to the sum mod 4 of their horizontal and vertical neighbors in a random 0..3 nX3 array.
 * @author Gregory Morse
 */
public class A220802 extends LambdaSequence {

  /** Construct the sequence. */
  public A220802() {
    super(1, n -> NeighborSumImageCount.count(Math.toIntExact(n), 3, Directions.VERTICAL, 4));
  }
}
