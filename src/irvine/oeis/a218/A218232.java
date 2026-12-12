package irvine.oeis.a218;

import irvine.oeis.HilltopMapSequence;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218232 Hilltop maps: number of nX7 binary arrays indicating the locations of corresponding elements not exceeded by any horizontal, vertical or antidiagonal neighbor in a random 0..2 nX7 array.
 * @author Gregory Morse
 */
public class A218232 extends HilltopMapSequence {

  /** Construct the sequence. */
  public A218232() {
    super(7, 2, Directions.VERTICAL_ANTIDIAGONAL);
  }
}
