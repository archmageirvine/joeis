package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269282
 * @author Gregory Morse
 */
public class A269282 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269282() {
    super(7, 4, 3, Directions.VERTICAL_ONLY_ANTIDIAGONAL, true);
  }
}
