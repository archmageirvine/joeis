package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232594
 * @author Gregory Morse
 */
public class A232594 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232594() {
    super(6, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true);
  }
}
