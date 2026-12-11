package irvine.oeis.a218;

import irvine.oeis.HilltopMapSequence;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218284 Hilltop maps: number of nX4 binary arrays indicating the locations of corresponding elements not exceeded by any horizontal or vertical neighbor in a random 0..4 nX4 array.
 * @author Gregory Morse
 */
public class A218284 extends HilltopMapSequence {

  /** Construct the sequence. */
  public A218284() {
    super(4, 4, Directions.VERTICAL);
  }
}
