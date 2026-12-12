package irvine.oeis.a218;

import irvine.oeis.HilltopMapSequence;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218815 Hilltop maps: number of 6Xn binary arrays indicating the locations of corresponding elements not exceeded by any horizontal or antidiagonal neighbor in a random 0..3 6Xn array.
 * @author Gregory Morse
 */
public class A218815 extends HilltopMapSequence {

  /** Construct the sequence. */
  public A218815() {
    super(6, 3, Directions.VERTICAL_ONLY_ANTIDIAGONAL);
  }
}
