package irvine.oeis.a218;

import irvine.oeis.HilltopMapSequence;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218814 Hilltop maps: number of 5Xn binary arrays indicating the locations of corresponding elements not exceeded by any horizontal or antidiagonal neighbor in a random 0..3 5Xn array.
 * @author Gregory Morse
 */
public class A218814 extends HilltopMapSequence {

  /** Construct the sequence. */
  public A218814() {
    super(5, 3, Directions.VERTICAL_ONLY_ANTIDIAGONAL);
  }
}
