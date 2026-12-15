package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232596
 * @author Gregory Morse
 */
public class A232596 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232596() {
    super(8, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true);
  }
}
