package irvine.oeis.a218;

import irvine.oeis.HilltopMapSequence;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A218636 Hilltop maps: number of nX6 binary arrays indicating the locations of corresponding elements not exceeded by any horizontal, diagonal or antidiagonal neighbor in a random 0..3 nX6 array.
 * @author Gregory Morse
 */
public class A218636 extends HilltopMapSequence {

  /** Construct the sequence. */
  public A218636() {
    super(6, 3, Directions.DIAGONAL_ANTIDIAGONAL);
  }
}
