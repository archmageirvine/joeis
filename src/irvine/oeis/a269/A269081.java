package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269081 Number of 7Xn binary arrays with some element plus some horizontally, diagonally or antidiagonally adjacent neighbor totalling two not more than once.
 * @author Gregory Morse
 */
public class A269081 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269081() {
    super(7, 2, 2, Directions.VERTICAL_BOTH_DIAGONALS, false);
  }
}
