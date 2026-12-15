package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232595
 * @author Gregory Morse
 */
public class A232595 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232595() {
    super(7, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true);
  }
}
