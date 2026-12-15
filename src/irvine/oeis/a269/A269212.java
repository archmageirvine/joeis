package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269212
 * @author Gregory Morse
 */
public class A269212 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269212() {
    super(6, 4, 3, Directions.DIAGONAL_ANTIDIAGONAL, true);
  }
}
