package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269001 Number of 7Xn binary arrays with some element plus some horizontally or antidiagonally adjacent neighbor totalling two not more than once.
 * @author Gregory Morse
 */
public class A269001 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269001() {
    super(7, 2, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL, false);
  }
}
