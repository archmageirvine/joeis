package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborSumImageCount;

/**
 * A220253 Sum of neighbor maps: number of nX5 binary arrays indicating the locations of corresponding elements equal to the sum mod 3 of their king-move neighbors in a random 0..2 nX5 array.
 * @author Gregory Morse
 */
public class A220253 extends LambdaSequence {

  /** Construct the sequence. */
  public A220253() {
    super(1, n -> NeighborSumImageCount.count(Math.toIntExact(n), 5, Directions.KING, 3));
  }
}
