package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232388
 * @author Gregory Morse
 */
public class A232388 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232388() {
    super(6, 3, Directions.VERTICAL_ANTIDIAGONAL, true);
  }
}
