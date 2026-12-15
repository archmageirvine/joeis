package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269900
 * @author Gregory Morse
 */
public class A269900 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269900() {
    super(6, 7, 6, Directions.VERTICAL, true);
  }
}
