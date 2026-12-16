package irvine.oeis.a268;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A268808 Number of nX7 0..2 arrays with some element plus some horizontally, vertically or antidiagonally adjacent neighbor totalling two not more than once.
 * @author Gregory Morse
 */
public class A268808 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A268808() {
    super(7, 3, 2, Directions.VERTICAL_ANTIDIAGONAL, false);
  }
}
