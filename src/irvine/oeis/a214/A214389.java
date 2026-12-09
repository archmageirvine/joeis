package irvine.oeis.a214;

import irvine.oeis.IntervalTriangleArray;
import irvine.oeis.IntervalTriangleArray.Condition;
import irvine.oeis.triangle.ArraySelector;

/**
 * A214389 Number of 7X7X7 triangular 0..n arrays with no element lying outside the (possibly reversed) range delimited by its sw and se neighbors, and no element equal to its horizontal neighbors.
 * @author Gregory Morse
 */
public class A214389 extends ArraySelector {

  /** Construct the sequence. */
  public A214389() {
    super(1, new IntervalTriangleArray(1, 1, 1, Condition.UNEQUAL), 1, n -> new int[] {7, n});
  }
}
