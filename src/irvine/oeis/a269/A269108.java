package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269108 Number of n X 7 0..3 arrays with some element plus some horizontally or vertically adjacent neighbor totalling three no more than once.
 * @author Gregory Morse
 */
public class A269108 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269108() {
    super(7, 4, 3, Directions.VERTICAL, false);
  }
}
