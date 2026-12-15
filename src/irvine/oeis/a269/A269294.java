package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269294
 * @author Gregory Morse
 */
public class A269294 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269294() {
    super(6, 4, 3, Directions.VERTICAL_ONLY_ANTIDIAGONAL, false);
  }
}
