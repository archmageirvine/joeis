package irvine.oeis.a270;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A270116 Number of nX6 0..7 arrays with some element plus some horizontally or vertically adjacent neighbor totalling seven exactly once.
 * @author Gregory Morse
 */
public class A270116 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A270116() {
    super(6, 8, 7, Directions.VERTICAL, true);
  }
}
