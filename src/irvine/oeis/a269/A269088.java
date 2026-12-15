package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269088
 * @author Gregory Morse
 */
public class A269088 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269088() {
    super(7, 2, 2, Directions.VERTICAL_ANTIDIAGONAL, false);
  }
}
