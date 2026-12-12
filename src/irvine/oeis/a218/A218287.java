package irvine.oeis.a218;

import irvine.oeis.HilltopMapSequence;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218287 Hilltop maps: number of nX7 binary arrays indicating the locations of corresponding elements not exceeded by any horizontal or vertical neighbor in a random 0..4 nX7 array.
 * @author Gregory Morse
 */
public class A218287 extends HilltopMapSequence {

  /** Construct the sequence. */
  public A218287() {
    super(7, 4, Directions.VERTICAL);
  }
}
