package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269765 Number of nX6 0..5 arrays with some element plus some horizontally or vertically adjacent neighbor totalling five exactly once.
 * @author Gregory Morse
 */
public class A269765 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269765() {
    super(6, 6, 5, Directions.VERTICAL, true);
  }
}
