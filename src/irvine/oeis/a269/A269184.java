package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269184
 * @author Gregory Morse
 */
public class A269184 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269184() {
    super(6, 4, 3, Directions.KING, true);
  }
}
