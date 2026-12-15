package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269295
 * @author Gregory Morse
 */
public class A269295 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269295() {
    super(7, 4, 3, Directions.VERTICAL_ONLY_ANTIDIAGONAL, false);
  }
}
