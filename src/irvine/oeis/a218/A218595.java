package irvine.oeis.a218;

import irvine.oeis.HilltopMapSequence;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218595 Hilltop maps: number of 4Xn binary arrays indicating the locations of corresponding elements not exceeded by any horizontal or antidiagonal neighbor in a random 0..2 4Xn array.
 * @author Gregory Morse
 */
public class A218595 extends HilltopMapSequence {

  /** Construct the sequence. */
  public A218595() {
    super(4, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL);
  }
}
