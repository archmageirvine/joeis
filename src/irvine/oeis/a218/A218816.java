package irvine.oeis.a218;

import irvine.oeis.HilltopMapSequence;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218816 Hilltop maps: number of 7Xn binary arrays indicating the locations of corresponding elements not exceeded by any horizontal or antidiagonal neighbor in a random 0..3 7Xn array.
 * @author Gregory Morse
 */
public class A218816 extends HilltopMapSequence {

  /** Construct the sequence. */
  public A218816() {
    super(7, 3, Directions.VERTICAL_ONLY_ANTIDIAGONAL);
  }
}
