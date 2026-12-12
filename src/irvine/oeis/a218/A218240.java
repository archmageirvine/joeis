package irvine.oeis.a218;

import irvine.oeis.HilltopMapSequence;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218240 Hilltop maps: number of n X 6 binary arrays indicating the locations of corresponding elements not exceeded by any king-move neighbor in a random 0..3 n X 6 array.
 * @author Gregory Morse
 */
public class A218240 extends HilltopMapSequence {

  /** Construct the sequence. */
  public A218240() {
    super(6, 3, Directions.KING);
  }
}
