package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269887 Number of nX7 0..5 arrays with some element plus some horizontally, diagonally, antidiagonally or vertically adjacent neighbor totalling five exactly once.
 * @author Gregory Morse
 */
public class A269887 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269887() {
    super(7, 6, 5, Directions.KING, true);
  }
}
