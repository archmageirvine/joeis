package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269150
 * @author Gregory Morse
 */
public class A269150 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269150() {
    super(6, 4, 3, Directions.VERTICAL_ANTIDIAGONAL, true);
  }
}
