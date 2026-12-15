package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269826
 * @author Gregory Morse
 */
public class A269826 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269826() {
    super(5, 5, 4, Directions.KING, true);
  }
}
