package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269885 Number of nX5 0..5 arrays with some element plus some horizontally, diagonally, antidiagonally or vertically adjacent neighbor totalling five exactly once.
 * @author Gregory Morse
 */
public class A269885 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269885() {
    super(5, 6, 5, Directions.KING, true);
  }
}
