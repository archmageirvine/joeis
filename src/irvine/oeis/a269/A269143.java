package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumArray;

/**
 * A269143
 * @author Gregory Morse
 */
public class A269143 extends SinglePairSumArray {

  /** Construct the sequence. */
  public A269143() {
    super(4, 3, Directions.VERTICAL_ANTIDIAGONAL, false);
  }
}
