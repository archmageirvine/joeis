package irvine.oeis.a218;

import irvine.oeis.HilltopMapSequence;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218192 Hilltop maps: number of nX4 binary arrays indicating the locations of corresponding elements not exceeded by any horizontal or vertical neighbor in a random 0..3 nX4 array.
 * @author Gregory Morse
 */
public class A218192 extends HilltopMapSequence {

  /** Construct the sequence. */
  public A218192() {
    super(4, 3, Directions.VERTICAL);
  }
}
