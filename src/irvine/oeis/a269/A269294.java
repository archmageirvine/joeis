package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269294 Number of 6Xn 0..3 arrays with some element plus some horizontally or antidiagonally adjacent neighbor totalling three no more than once.
 * @author Gregory Morse
 */
public class A269294 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269294() {
    super(6, 4, 3, Directions.VERTICAL_ONLY_ANTIDIAGONAL, false);
  }
}
