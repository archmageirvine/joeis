package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232837
 * @author Gregory Morse
 */
public class A232837 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232837() {
    super(6, 2, Directions.DIAGONAL_ANTIDIAGONAL, false);
  }
}
