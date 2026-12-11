package irvine.oeis.a221;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborSumImageCount;

/**
 * A221071 Sum of neighbor maps: number of nX7 binary arrays indicating the locations of corresponding elements equal to the sum mod 4 of their king-move neighbors in a random 0..3 nX7 array.
 * @author Gregory Morse
 */
public class A221071 extends LambdaSequence {

  /** Construct the sequence. */
  public A221071() {
    super(1, n -> NeighborSumImageCount.count(Math.toIntExact(n), 7, Directions.KING, 4));
  }
}
