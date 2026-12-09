package irvine.oeis.a214;

import irvine.oeis.IntervalTriangleArray;
import irvine.oeis.IntervalTriangleArray.Condition;
import irvine.oeis.triangle.ArraySelector;

/**
 * A214535 Number of n X n X n triangular 0..3 arrays with no element lying outside the (possibly reversed) range delimited by its sw and se neighbors, and every horizontal row having the same average value.
 * @author Gregory Morse
 */
public class A214535 extends ArraySelector {

  /** Construct the sequence. */
  public A214535() {
    super(1, new IntervalTriangleArray(1, 1, 1, Condition.SAME_AVERAGE), 1, n -> new int[] {n, 3});
  }
}
