package irvine.oeis.a219;

import irvine.oeis.HilltopMapSequence;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A219061 Hilltop maps: number of nX6 binary arrays indicating the locations of corresponding elements not exceeded by any horizontal, diagonal or antidiagonal neighbor in a random 0..2 nX6 array.
 * @author Gregory Morse
 */
public class A219061 extends HilltopMapSequence {

  /** Construct the sequence. */
  public A219061() {
    super(6, 2, Directions.DIAGONAL_ANTIDIAGONAL);
  }
}
