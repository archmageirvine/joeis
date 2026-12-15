package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232404
 * @author Gregory Morse
 */
public class A232404 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232404() {
    super(7, 2, Directions.VERTICAL, true);
  }
}
