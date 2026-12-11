package irvine.oeis.a218;

import irvine.oeis.HilltopMapSequence;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218194 Hilltop maps: number of nX6 binary arrays indicating the locations of corresponding elements not exceeded by any horizontal or vertical neighbor in a random 0..3 nX6 array.
 * @author Gregory Morse
 */
public class A218194 extends HilltopMapSequence {

  /** Construct the sequence. */
  public A218194() {
    super(6, 3, Directions.VERTICAL);
  }
}
