package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269200
 * @author Gregory Morse
 */
public class A269200 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269200() {
    super(7, 4, 3, Directions.DIAGONAL_ANTIDIAGONAL, false);
  }
}
