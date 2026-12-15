package irvine.oeis.a270;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A270116
 * @author Gregory Morse
 */
public class A270116 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A270116() {
    super(6, 8, 7, Directions.VERTICAL, true);
  }
}
