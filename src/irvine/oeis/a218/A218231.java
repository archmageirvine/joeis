package irvine.oeis.a218;

import irvine.oeis.HilltopMapSequence;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218231 Hilltop maps: number of nX6 binary arrays indicating the locations of corresponding elements not exceeded by any horizontal, vertical or antidiagonal neighbor in a random 0..2 nX6 array.
 * @author Gregory Morse
 */
public class A218231 extends HilltopMapSequence {

  /** Construct the sequence. */
  public A218231() {
    super(6, 2, Directions.VERTICAL_ANTIDIAGONAL);
  }
}
