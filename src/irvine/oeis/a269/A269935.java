package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269935 Number of n X 5 0..6 arrays with some element plus some horizontally, diagonally, antidiagonally or vertically adjacent neighbor totalling six exactly once.
 * @author Gregory Morse
 */
public class A269935 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269935() {
    super(5, 7, 6, Directions.KING, true);
  }
}
