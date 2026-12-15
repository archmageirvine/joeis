package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232577
 * @author Gregory Morse
 */
public class A232577 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232577() {
    super(7, 2, Directions.VERTICAL_ANTIDIAGONAL, false);
  }
}
