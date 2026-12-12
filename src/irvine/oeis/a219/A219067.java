package irvine.oeis.a219;

import irvine.oeis.HilltopMapSequence;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A219067 Hilltop maps: number of 6 X n binary arrays indicating the locations of corresponding elements not exceeded by any horizontal, diagonal or antidiagonal neighbor in a random 0..2 6 X n array.
 * @author Gregory Morse
 */
public class A219067 extends HilltopMapSequence {

  /** Construct the sequence. */
  public A219067() {
    super(6, 2, Directions.VERTICAL_BOTH_DIAGONALS);
  }
}
