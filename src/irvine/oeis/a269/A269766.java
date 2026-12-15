package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269766
 * @author Gregory Morse
 */
public class A269766 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269766() {
    super(7, 6, 5, Directions.VERTICAL, true);
  }
}
