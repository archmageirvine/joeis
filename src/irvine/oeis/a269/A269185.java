package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269185
 * @author Gregory Morse
 */
public class A269185 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269185() {
    super(7, 4, 3, Directions.KING, true);
  }
}
