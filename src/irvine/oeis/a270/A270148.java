package irvine.oeis.a270;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A270148 Number of nX5 0..7 arrays with some element plus some horizontally, diagonally, antidiagonally or vertically adjacent neighbor totalling seven exactly once.
 * @author Gregory Morse
 */
public class A270148 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A270148() {
    super(5, 8, 7, Directions.KING, true);
  }
}
