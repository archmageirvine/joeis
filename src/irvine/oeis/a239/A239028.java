package irvine.oeis.a239;

import irvine.oeis.ResiduePrefixSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A239028 Number of nX6 0..2 arrays with no element equal to the sum of elements to its left or one plus the sum of elements above it, modulo 3.
 * @author Gregory Morse
 */
public class A239028 extends ArraySelector {

  /** Construct the sequence. */
  public A239028() {
    super(1, new ResiduePrefixSumArray(1, 1, 1, 3, 0, 1), 1, n -> new int[] {n, 6});
  }
}
