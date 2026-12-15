package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumStrip;

/**
 * A269151
 * @author Gregory Morse
 */
public class A269151 extends SinglePairSumStrip {

  /** Construct the sequence. */
  public A269151() {
    super(7, 4, 3, Directions.VERTICAL_ANTIDIAGONAL, true);
  }
}
