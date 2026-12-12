package irvine.oeis.a219;

import irvine.oeis.HilltopMapTable;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.LambdaSequence;

/**
 * A219057 Hilltop maps: number of n X n binary arrays indicating the locations of corresponding elements not exceeded by any horizontal, diagonal or antidiagonal neighbor in a random 0..2 n X n array.
 * @author Gregory Morse
 */
public class A219057 extends LambdaSequence {

  /** Construct the sequence. */
  public A219057() {
    super(1, n -> HilltopMapTable.count(Math.toIntExact(n), Math.toIntExact(n), 2, Directions.DIAGONAL_ANTIDIAGONAL));
  }
}
