package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269828
 * @author Gregory Morse
 */
public class A269828 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269828() {
    super(7, 5, 4, Directions.KING, true);
  }
}
