package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269096
 * @author Gregory Morse
 */
public class A269096 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269096() {
    super(7, 4, 3, Directions.VERTICAL, true);
  }
}
