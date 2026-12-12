package irvine.oeis.a218;

import irvine.oeis.HilltopMapTable;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LambdaSequence;

/**
 * A218226 Hilltop maps: number of n X n binary arrays indicating the locations of corresponding elements not exceeded by any horizontal, vertical or antidiagonal neighbor in a random 0..2 n X n array.
 * @author Gregory Morse
 */
public class A218226 extends LambdaSequence {

  /** Construct the sequence. */
  public A218226() {
    super(1, n -> HilltopMapTable.count(Math.toIntExact(n), Math.toIntExact(n), 2, Directions.VERTICAL_ANTIDIAGONAL));
  }
}
