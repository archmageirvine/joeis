package irvine.oeis.a239;

import irvine.oeis.ResiduePrefixSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A239821 Number of 3Xn 0..3 arrays with no element equal to zero plus the sum of elements to its left or one plus the sum of the elements above it, modulo 4.
 * @author Gregory Morse
 */
public class A239821 extends ArraySelector {

  /** Construct the sequence. */
  public A239821() {
    super(1, new ResiduePrefixSumArray(1, 1, 1, 4, 0, 1), 1, n -> new int[] {3, n});
  }
}
