package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269218
 * @author Gregory Morse
 */
public class A269218 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269218() {
    super(5, 4, 3, Directions.VERTICAL_BOTH_DIAGONALS, true);
  }
}
