package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269218 Number of 5Xn 0..3 arrays with some element plus some horizontally, diagonally or antidiagonally adjacent neighbor totalling three exactly once.
 * @author Gregory Morse
 */
public class A269218 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269218() {
    super(5, 4, 3, Directions.VERTICAL_BOTH_DIAGONALS, true);
  }
}
