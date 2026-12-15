package irvine.oeis.a270;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A270117
 * @author Gregory Morse
 */
public class A270117 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A270117() {
    super(7, 8, 7, Directions.VERTICAL, true);
  }
}
