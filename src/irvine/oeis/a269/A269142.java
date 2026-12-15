package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269142
 * @author Gregory Morse
 */
public class A269142 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269142() {
    super(7, 4, 3, Directions.VERTICAL_ANTIDIAGONAL, false);
  }
}
