package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269765
 * @author Gregory Morse
 */
public class A269765 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269765() {
    super(6, 6, 5, Directions.VERTICAL, true);
  }
}
