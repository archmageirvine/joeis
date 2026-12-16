package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269828 Number of nX7 0..4 arrays with some element plus some horizontally, diagonally, antidiagonally or vertically adjacent neighbor totalling four exactly once.
 * @author Gregory Morse
 */
public class A269828 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269828() {
    super(7, 5, 4, Directions.KING, true);
  }
}
