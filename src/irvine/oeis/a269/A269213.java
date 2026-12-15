package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269213
 * @author Gregory Morse
 */
public class A269213 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269213() {
    super(7, 4, 3, Directions.DIAGONAL_ANTIDIAGONAL, true);
  }
}
