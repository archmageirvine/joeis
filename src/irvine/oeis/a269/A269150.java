package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269150 Number of nX6 0..3 arrays with some element plus some horizontally, antidiagonally or vertically adjacent neighbor totalling three exactly once.
 * @author Gregory Morse
 */
public class A269150 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269150() {
    super(6, 4, 3, Directions.VERTICAL_ANTIDIAGONAL, true);
  }
}
