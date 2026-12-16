package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269281 Number of 6Xn 0..3 arrays with some element plus some horizontally or antidiagonally adjacent neighbor totalling three exactly once.
 * @author Gregory Morse
 */
public class A269281 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269281() {
    super(6, 4, 3, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true);
  }
}
