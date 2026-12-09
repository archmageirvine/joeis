package irvine.oeis.a239;

import irvine.oeis.ResiduePrefixSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A239042 Number of nX3 0..3 arrays with no element equal to one plus the sum of elements to its left or one plus the sum of elements above it, modulo 4.
 * @author Gregory Morse
 */
public class A239042 extends ArraySelector {

  /** Construct the sequence. */
  public A239042() {
    super(1, new ResiduePrefixSumArray(1, 1, 1, 4, 1, 1), 1, n -> new int[] {n, 3});
  }
}
