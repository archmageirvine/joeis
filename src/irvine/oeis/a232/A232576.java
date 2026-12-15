package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232576
 * @author Gregory Morse
 */
public class A232576 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232576() {
    super(6, 2, Directions.VERTICAL_ANTIDIAGONAL, false);
  }
}
