package irvine.oeis.a221;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.NeighborSumImageCount;

/**
 * A221065 Sum of neighbor maps: number of n X n binary arrays indicating the locations of corresponding elements equal to the sum mod 4 of their king-move neighbors in a random 0..3 n X n array.
 * @author Gregory Morse
 */
public class A221065 extends LambdaSequence {

  /** Construct the sequence. */
  public A221065() {
    super(1, n -> NeighborSumImageCount.count(Math.toIntExact(n), Math.toIntExact(n), Directions.KING, 4));
  }
}
