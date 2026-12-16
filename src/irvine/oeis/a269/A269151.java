package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269151 Number of n X 7 0..3 arrays with some element plus some horizontally, antidiagonally or vertically adjacent neighbor totalling three exactly once.
 * @author Gregory Morse
 */
public class A269151 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269151() {
    super(7, 4, 3, Directions.VERTICAL_ANTIDIAGONAL, true);
  }
}
