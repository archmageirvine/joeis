package irvine.oeis.a270;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A270117 Number of nX7 0..7 arrays with some element plus some horizontally or vertically adjacent neighbor totalling seven exactly once.
 * @author Gregory Morse
 */
public class A270117 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A270117() {
    super(7, 8, 7, Directions.VERTICAL, true);
  }
}
