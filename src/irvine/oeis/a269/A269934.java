package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269934
 * @author Gregory Morse
 */
public class A269934 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269934() {
    super(4, 7, 6, Directions.KING, true);
  }
}
