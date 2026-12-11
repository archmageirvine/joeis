package irvine.oeis.a221;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborSumImageCount;

/**
 * A221069 Sum of neighbor maps: number of nX5 binary arrays indicating the locations of corresponding elements equal to the sum mod 4 of their king-move neighbors in a random 0..3 nX5 array.
 * @author Gregory Morse
 */
public class A221069 extends LambdaSequence {

  /** Construct the sequence. */
  public A221069() {
    super(1, n -> NeighborSumImageCount.count(Math.toIntExact(n), 5, Directions.KING, 4));
  }
}
