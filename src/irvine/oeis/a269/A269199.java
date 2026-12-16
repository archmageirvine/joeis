package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269199 Number of nX6 0..3 arrays with some element plus some horizontally, diagonally or antidiagonally adjacent neighbor totalling three no more than once.
 * @author Gregory Morse
 */
public class A269199 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269199() {
    super(6, 4, 3, Directions.DIAGONAL_ANTIDIAGONAL, false);
  }
}
