package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269207 Number of 7Xn 0..3 arrays with some element plus some horizontally, diagonally or antidiagonally adjacent neighbor totalling three no more than once.
 * @author Gregory Morse
 */
public class A269207 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269207() {
    super(7, 4, 3, Directions.VERTICAL_BOTH_DIAGONALS, false);
  }
}
