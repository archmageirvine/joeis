package irvine.oeis.a270;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A270149
 * @author Gregory Morse
 */
public class A270149 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A270149() {
    super(6, 8, 7, Directions.KING, true);
  }
}
