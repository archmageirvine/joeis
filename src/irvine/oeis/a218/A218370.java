package irvine.oeis.a218;

import irvine.oeis.HilltopMapSequence;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218370 Hilltop maps: number of n X 6 binary arrays indicating the locations of corresponding elements not exceeded by any horizontal, vertical or antidiagonal neighbor in a random 0..3 n X 6 array.
 * @author Gregory Morse
 */
public class A218370 extends HilltopMapSequence {

  /** Construct the sequence. */
  public A218370() {
    super(6, 3, Directions.VERTICAL_ANTIDIAGONAL);
  }
}
