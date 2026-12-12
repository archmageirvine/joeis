package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborSumImageCount;

/**
 * A220252 Sum of neighbor maps: number of nX4 binary arrays indicating the locations of corresponding elements equal to the sum mod 3 of their king-move neighbors in a random 0..2 nX4 array.
 * @author Gregory Morse
 */
public class A220252 extends LambdaSequence {

  /** Construct the sequence. */
  public A220252() {
    super(1, n -> NeighborSumImageCount.count(Math.toIntExact(n), 4, Directions.KING, 3));
  }
}
