package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269934 Number of nX4 0..6 arrays with some element plus some horizontally, diagonally, antidiagonally or vertically adjacent neighbor totalling six exactly once.
 * @author Gregory Morse
 */
public class A269934 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269934() {
    super(4, 7, 6, Directions.KING, true);
  }
}
