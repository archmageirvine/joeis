package irvine.oeis.a218;

import irvine.oeis.HilltopMapSequence;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218598 Hilltop maps: number of 7Xn binary arrays indicating the locations of corresponding elements not exceeded by any horizontal or antidiagonal neighbor in a random 0..2 7Xn array.
 * @author Gregory Morse
 */
public class A218598 extends HilltopMapSequence {

  /** Construct the sequence. */
  public A218598() {
    super(7, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL);
  }
}
