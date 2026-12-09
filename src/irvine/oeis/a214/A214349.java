package irvine.oeis.a214;

import irvine.oeis.IntervalTriangleArray;
import irvine.oeis.IntervalTriangleArray.Condition;
import irvine.oeis.triangle.ArraySelector;

/**
 * A214349 Number of nXnXn triangular 0..5 arrays with no element lying outside the (possibly reversed) range delimited by its sw and se neighbors.
 * @author Gregory Morse
 */
public class A214349 extends ArraySelector {

  /** Construct the sequence. */
  public A214349() {
    super(1, new IntervalTriangleArray(1, 1, 1, Condition.NONE), 1, n -> new int[] {n, 5});
  }
}
