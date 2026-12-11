package irvine.oeis.a218;

import irvine.oeis.HilltopMapSequence;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218193 Hilltop maps: number of nX5 binary arrays indicating the locations of corresponding elements not exceeded by any horizontal or vertical neighbor in a random 0..3 nX5 array.
 * @author Gregory Morse
 */
public class A218193 extends HilltopMapSequence {

  /** Construct the sequence. */
  public A218193() {
    super(5, 3, Directions.VERTICAL);
  }
}
