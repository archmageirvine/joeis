package irvine.oeis.a268;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A268788 Number of nX7 binary arrays with some element plus some horizontally, vertically or antidiagonally adjacent neighbor totalling two exactly once.
 * @author Gregory Morse
 */
public class A268788 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A268788() {
    super(7, 2, 2, Directions.VERTICAL_ANTIDIAGONAL, true);
  }
}
