package irvine.oeis.a218;

import irvine.oeis.HilltopMapSequence;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218285 Hilltop maps: number of n X 5 binary arrays indicating the locations of corresponding elements not exceeded by any horizontal or vertical neighbor in a random 0..4 n X 5 array.
 * @author Gregory Morse
 */
public class A218285 extends HilltopMapSequence {

  /** Construct the sequence. */
  public A218285() {
    super(5, 4, Directions.VERTICAL);
  }
}
