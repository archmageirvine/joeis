package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269886
 * @author Gregory Morse
 */
public class A269886 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269886() {
    super(6, 6, 5, Directions.KING, true);
  }
}
