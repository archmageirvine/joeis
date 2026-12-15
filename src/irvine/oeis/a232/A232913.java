package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232913
 * @author Gregory Morse
 */
public class A232913 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232913() {
    super(6, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL, false);
  }
}
