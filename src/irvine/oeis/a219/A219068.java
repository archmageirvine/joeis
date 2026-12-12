package irvine.oeis.a219;

import irvine.oeis.HilltopMapSequence;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A219068 Hilltop maps: number of 7Xn binary arrays indicating the locations of corresponding elements not exceeded by any horizontal, diagonal or antidiagonal neighbor in a random 0..2 7Xn array.
 * @author Gregory Morse
 */
public class A219068 extends HilltopMapSequence {

  /** Construct the sequence. */
  public A219068() {
    super(7, 2, Directions.VERTICAL_BOTH_DIAGONALS);
  }
}
