package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269901
 * @author Gregory Morse
 */
public class A269901 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269901() {
    super(7, 7, 6, Directions.VERTICAL, true);
  }
}
