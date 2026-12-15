package irvine.oeis.a232;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.ConsecutiveNeighborStrip;

/**
 * A232427
 * @author Gregory Morse
 */
public class A232427 extends ConsecutiveNeighborStrip {

  /** Construct the sequence. */
  public A232427() {
    super(4, 2, Directions.VERTICAL, false);
  }
}
