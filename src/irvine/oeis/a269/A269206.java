package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269206
 * @author Gregory Morse
 */
public class A269206 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269206() {
    super(6, 4, 3, Directions.VERTICAL_BOTH_DIAGONALS, false);
  }
}
