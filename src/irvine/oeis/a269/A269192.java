package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269192 Number of nX6 0..3 arrays with some element plus some horizontally, diagonally, antidiagonally or vertically adjacent neighbor totalling three no more than once.
 * @author Gregory Morse
 */
public class A269192 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269192() {
    super(6, 4, 3, Directions.KING, false);
  }
}
