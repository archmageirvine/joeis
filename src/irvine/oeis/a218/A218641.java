package irvine.oeis.a218;

import irvine.oeis.HilltopMapSequence;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218641 Hilltop maps: number of 6Xn binary arrays indicating the locations of corresponding elements not exceeded by any horizontal, diagonal or antidiagonal neighbor in a random 0..3 6Xn array.
 * @author Gregory Morse
 */
public class A218641 extends HilltopMapSequence {

  /** Construct the sequence. */
  public A218641() {
    super(6, 3, Directions.VERTICAL_BOTH_DIAGONALS);
  }
}
