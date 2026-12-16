package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269827 Number of nX6 0..4 arrays with some element plus some horizontally, diagonally, antidiagonally or vertically adjacent neighbor totalling four exactly once.
 * @author Gregory Morse
 */
public class A269827 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269827() {
    super(6, 5, 4, Directions.KING, true);
  }
}
