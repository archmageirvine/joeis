package irvine.oeis.a268;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A268892 Number of 7Xn binary arrays with some element plus some horizontally or antidiagonally adjacent neighbor totalling two exactly once.
 * @author Gregory Morse
 */
public class A268892 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A268892() {
    super(7, 2, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true);
  }
}
