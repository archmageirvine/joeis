package irvine.oeis.a218;

import irvine.oeis.HilltopMapSequence;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218230 Hilltop maps: number of nX5 binary arrays indicating the locations of corresponding elements not exceeded by any horizontal, vertical or antidiagonal neighbor in a random 0..2 nX5 array.
 * @author Gregory Morse
 */
public class A218230 extends HilltopMapSequence {

  /** Construct the sequence. */
  public A218230() {
    super(5, 2, Directions.VERTICAL_ANTIDIAGONAL);
  }
}
