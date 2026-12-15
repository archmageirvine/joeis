package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232574
 * @author Gregory Morse
 */
public class A232574 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232574() {
    super(4, 2, Directions.VERTICAL_ANTIDIAGONAL, false);
  }
}
