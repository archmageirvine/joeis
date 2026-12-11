package irvine.oeis.a218;

import irvine.oeis.HilltopMapSequence;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218286 Hilltop maps: number of nX6 binary arrays indicating the locations of corresponding elements not exceeded by any horizontal or vertical neighbor in a random 0..4 nX6 array.
 * @author Gregory Morse
 */
public class A218286 extends HilltopMapSequence {

  /** Construct the sequence. */
  public A218286() {
    super(6, 4, Directions.VERTICAL);
  }
}
