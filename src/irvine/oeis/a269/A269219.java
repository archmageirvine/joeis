package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269219 Number of 6Xn 0..3 arrays with some element plus some horizontally, diagonally or antidiagonally adjacent neighbor totalling three exactly once.
 * @author Gregory Morse
 */
public class A269219 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269219() {
    super(6, 4, 3, Directions.VERTICAL_BOTH_DIAGONALS, true);
  }
}
