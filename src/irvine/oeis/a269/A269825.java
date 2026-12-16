package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269825 Number of nX4 0..4 arrays with some element plus some horizontally, diagonally, antidiagonally or vertically adjacent neighbor totalling four exactly once.
 * @author Gregory Morse
 */
public class A269825 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269825() {
    super(4, 5, 4, Directions.KING, true);
  }
}
