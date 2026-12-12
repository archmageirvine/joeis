package irvine.oeis.a218;

import irvine.oeis.HilltopMapSequence;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218597 Hilltop maps: number of 6Xn binary arrays indicating the locations of corresponding elements not exceeded by any horizontal or antidiagonal neighbor in a random 0..2 6Xn array.
 * @author Gregory Morse
 */
public class A218597 extends HilltopMapSequence {

  /** Construct the sequence. */
  public A218597() {
    super(6, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL);
  }
}
