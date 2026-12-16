package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269936 Number of nX6 0..6 arrays with some element plus some horizontally, diagonally, antidiagonally or vertically adjacent neighbor totalling six exactly once.
 * @author Gregory Morse
 */
public class A269936 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269936() {
    super(6, 7, 6, Directions.KING, true);
  }
}
