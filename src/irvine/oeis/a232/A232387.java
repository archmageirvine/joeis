package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232387
 * @author Gregory Morse
 */
public class A232387 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232387() {
    super(5, 3, Directions.VERTICAL_ANTIDIAGONAL, true);
  }
}
