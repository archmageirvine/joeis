package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269885
 * @author Gregory Morse
 */
public class A269885 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269885() {
    super(5, 6, 5, Directions.KING, true);
  }
}
