package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232389
 * @author Gregory Morse
 */
public class A232389 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232389() {
    super(7, 3, Directions.VERTICAL_ANTIDIAGONAL, true);
  }
}
