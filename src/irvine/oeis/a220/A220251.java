package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborSumImageCount;

/**
 * A220251 Sum of neighbor maps: number of nX3 binary arrays indicating the locations of corresponding elements equal to the sum mod 3 of their king-move neighbors in a random 0..2 nX3 array.
 * @author Gregory Morse
 */
public class A220251 extends LambdaSequence {

  /** Construct the sequence. */
  public A220251() {
    super(1, n -> NeighborSumImageCount.count(Math.toIntExact(n), 3, Directions.KING, 3));
  }
}
