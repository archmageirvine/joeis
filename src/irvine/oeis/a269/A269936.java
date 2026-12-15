package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269936
 * @author Gregory Morse
 */
public class A269936 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269936() {
    super(6, 7, 6, Directions.KING, true);
  }
}
