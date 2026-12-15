package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A269136
 * @author Gregory Morse
 */
public class A269136 extends ArraySelector {

  /** Construct the sequence. */
  public A269136() {
    super(1, new SinglePairSumArray(4, 3, Directions.VERTICAL_ANTIDIAGONAL, false), 1, n -> new int[] {n, n});
  }
}
