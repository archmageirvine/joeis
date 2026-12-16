package irvine.oeis.a268;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A268977 Number of 7Xn 0..2 arrays with some element plus some horizontally or antidiagonally adjacent neighbor totalling two not more than once.
 * @author Gregory Morse
 */
public class A268977 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A268977() {
    super(7, 3, 2, Directions.VERTICAL_ONLY_ANTIDIAGONAL, false);
  }
}
