package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269192
 * @author Gregory Morse
 */
public class A269192 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269192() {
    super(6, 4, 3, Directions.KING, false);
  }
}
