package irvine.oeis.a269;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.SinglePairSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A269208
 * @author Gregory Morse
 */
public class A269208 extends ArraySelector {

  /** Construct the sequence. */
  public A269208() {
    super(1, new SinglePairSumArray(4, 3, Directions.DIAGONAL_ANTIDIAGONAL, true), 1, n -> new int[] {n, n});
  }
}
