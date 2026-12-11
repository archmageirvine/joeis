package irvine.oeis.a218;

import irvine.oeis.HilltopMapSequence;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218241 Hilltop maps: number of nX7 binary arrays indicating the locations of corresponding elements not exceeded by any king-move neighbor in a random 0..3 nX7 array.
 * @author Gregory Morse
 */
public class A218241 extends HilltopMapSequence {

  /** Construct the sequence. */
  public A218241() {
    super(7, 3, Directions.KING);
  }
}
