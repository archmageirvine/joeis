package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269199
 * @author Gregory Morse
 */
public class A269199 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269199() {
    super(6, 4, 3, Directions.DIAGONAL_ANTIDIAGONAL, false);
  }
}
