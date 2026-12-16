package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269826 Number of n X 5 0..4 arrays with some element plus some horizontally, diagonally, antidiagonally or vertically adjacent neighbor totalling four exactly once.
 * @author Gregory Morse
 */
public class A269826 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269826() {
    super(5, 5, 4, Directions.KING, true);
  }
}
