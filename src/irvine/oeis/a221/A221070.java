package irvine.oeis.a221;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborSumImageCount;

/**
 * A221070 Sum of neighbor maps: number of n X 6 binary arrays indicating the locations of corresponding elements equal to the sum mod 4 of their king-move neighbors in a random 0..3 n X 6 array.
 * @author Gregory Morse
 */
public class A221070 extends LambdaSequence {

  /** Construct the sequence. */
  public A221070() {
    super(1, n -> NeighborSumImageCount.count(Math.toIntExact(n), 6, Directions.KING, 4));
  }
}
