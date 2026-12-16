package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269886 Number of n X 6 0..5 arrays with some element plus some horizontally, diagonally, antidiagonally or vertically adjacent neighbor totalling five exactly once.
 * @author Gregory Morse
 */
public class A269886 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269886() {
    super(6, 6, 5, Directions.KING, true);
  }
}
