package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232575
 * @author Gregory Morse
 */
public class A232575 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232575() {
    super(5, 2, Directions.VERTICAL_ANTIDIAGONAL, false);
  }
}
