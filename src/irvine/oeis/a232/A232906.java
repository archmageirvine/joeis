package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232906
 * @author Gregory Morse
 */
public class A232906 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232906() {
    super(7, 2, Directions.HORIZONTAL_ANTIDIAGONAL, false);
  }
}
