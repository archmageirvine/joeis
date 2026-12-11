package irvine.oeis.a218;

import irvine.oeis.HilltopMapSequence;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218596 Hilltop maps: number of 5Xn binary arrays indicating the locations of corresponding elements not exceeded by any horizontal or antidiagonal neighbor in a random 0..2 5Xn array.
 * @author Gregory Morse
 */
public class A218596 extends HilltopMapSequence {

  /** Construct the sequence. */
  public A218596() {
    super(5, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL);
  }
}
