package irvine.oeis.a218;

import irvine.oeis.HilltopMapTable;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LambdaSequence;

/**
 * A218632 Hilltop maps: number of n X n binary arrays indicating the locations of corresponding elements not exceeded by any horizontal, diagonal or antidiagonal neighbor in a random 0..3 n X n array.
 * @author Gregory Morse
 */
public class A218632 extends LambdaSequence {

  /** Construct the sequence. */
  public A218632() {
    super(1, n -> HilltopMapTable.count(Math.toIntExact(n), Math.toIntExact(n), 3, Directions.DIAGONAL_ANTIDIAGONAL));
  }
}
