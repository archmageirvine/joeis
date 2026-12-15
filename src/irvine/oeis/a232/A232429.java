package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232429
 * @author Gregory Morse
 */
public class A232429 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232429() {
    super(6, 2, Directions.VERTICAL, false);
  }
}
