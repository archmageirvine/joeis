package irvine.oeis.a270;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A270148
 * @author Gregory Morse
 */
public class A270148 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A270148() {
    super(5, 8, 7, Directions.KING, true);
  }
}
