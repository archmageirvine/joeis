package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269041
 * @author Gregory Morse
 */
public class A269041 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269041() {
    super(7, 3, 2, Directions.VERTICAL_BOTH_DIAGONALS, true);
  }
}
