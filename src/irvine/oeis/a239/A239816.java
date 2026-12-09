package irvine.oeis.a239;

import irvine.oeis.ResiduePrefixSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A239816 Number of nX5 0..3 arrays with no element equal to zero plus the sum of elements to its left or one plus the sum of elements above it, modulo 4.
 * @author Gregory Morse
 */
public class A239816 extends ArraySelector {

  /** Construct the sequence. */
  public A239816() {
    super(1, new ResiduePrefixSumArray(1, 1, 1, 4, 0, 1), 1, n -> new int[] {n, 5});
  }
}
