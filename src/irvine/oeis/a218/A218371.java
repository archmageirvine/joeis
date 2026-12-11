package irvine.oeis.a218;

import irvine.oeis.HilltopMapSequence;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218371 Hilltop maps: number of nX7 binary arrays indicating the locations of corresponding elements not exceeded by any horizontal, vertical or antidiagonal neighbor in a random 0..3 nX7 array.
 * @author Gregory Morse
 */
public class A218371 extends HilltopMapSequence {

  /** Construct the sequence. */
  public A218371() {
    super(7, 3, Directions.VERTICAL_ANTIDIAGONAL);
  }
}
