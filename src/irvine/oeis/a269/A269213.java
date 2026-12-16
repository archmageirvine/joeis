package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269213 Number of nX7 0..3 arrays with some element plus some horizontally, diagonally or antidiagonally adjacent neighbor totalling three exactly once.
 * @author Gregory Morse
 */
public class A269213 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269213() {
    super(7, 4, 3, Directions.DIAGONAL_ANTIDIAGONAL, true);
  }
}
