package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269142 Number of nX7 0..3 arrays with some element plus some horizontally, antidiagonally or vertically adjacent neighbor totalling three no more than once.
 * @author Gregory Morse
 */
public class A269142 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269142() {
    super(7, 4, 3, Directions.VERTICAL_ANTIDIAGONAL, false);
  }
}
