package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269141
 * @author Gregory Morse
 */
public class A269141 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269141() {
    super(6, 4, 3, Directions.VERTICAL_ANTIDIAGONAL, false);
  }
}
