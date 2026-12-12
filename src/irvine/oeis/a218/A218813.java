package irvine.oeis.a218;

import irvine.oeis.HilltopMapSequence;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218813 Hilltop maps: number of 4Xn binary arrays indicating the locations of corresponding elements not exceeded by any horizontal or antidiagonal neighbor in a random 0..3 4Xn array.
 * @author Gregory Morse
 */
public class A218813 extends HilltopMapSequence {

  /** Construct the sequence. */
  public A218813() {
    super(4, 3, Directions.VERTICAL_ONLY_ANTIDIAGONAL);
  }
}
