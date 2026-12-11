package irvine.oeis.a219;

import irvine.oeis.HilltopMapSequence;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A219062 Hilltop maps: number of nX7 binary arrays indicating the locations of corresponding elements not exceeded by any horizontal, diagonal or antidiagonal neighbor in a random 0..2 nX7 array.
 * @author Gregory Morse
 */
public class A219062 extends HilltopMapSequence {

  /** Construct the sequence. */
  public A219062() {
    super(7, 2, Directions.DIAGONAL_ANTIDIAGONAL);
  }
}
