package irvine.oeis.a239;

import irvine.oeis.ResiduePrefixSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A239655 Number of 7Xn 0..3 arrays with no element equal to zero plus the sum of elements to its left or two plus the sum of the elements above it, modulo 4.
 * @author Gregory Morse
 */
public class A239655 extends ArraySelector {

  /** Construct the sequence. */
  public A239655() {
    super(1, new ResiduePrefixSumArray(1, 1, 1, 4, 0, 2), 1, n -> new int[] {7, n});
  }
}
