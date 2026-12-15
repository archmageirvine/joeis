package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269887
 * @author Gregory Morse
 */
public class A269887 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269887() {
    super(7, 6, 5, Directions.KING, true);
  }
}
