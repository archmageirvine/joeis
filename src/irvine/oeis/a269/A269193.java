package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269193
 * @author Gregory Morse
 */
public class A269193 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269193() {
    super(7, 4, 3, Directions.KING, false);
  }
}
