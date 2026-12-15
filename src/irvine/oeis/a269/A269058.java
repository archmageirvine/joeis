package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269058
 * @author Gregory Morse
 */
public class A269058 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269058() {
    super(7, 3, 2, Directions.VERTICAL_BOTH_DIAGONALS, false);
  }
}
