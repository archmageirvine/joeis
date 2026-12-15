package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232578
 * @author Gregory Morse
 */
public class A232578 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232578() {
    super(8, 2, Directions.VERTICAL_ANTIDIAGONAL, false);
  }
}
