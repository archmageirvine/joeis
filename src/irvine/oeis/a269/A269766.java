package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269766 Number of n X 7 0..5 arrays with some element plus some horizontally or vertically adjacent neighbor totalling five exactly once.
 * @author Gregory Morse
 */
public class A269766 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269766() {
    super(7, 6, 5, Directions.VERTICAL, true);
  }
}
