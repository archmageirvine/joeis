package irvine.oeis.a238;

import irvine.oeis.ResiduePrefixSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A238994 Number of nX5 0..3 arrays with no element equal to two plus the sum of elements to its left or two plus the sum of elements above it, modulo 4.
 * @author Gregory Morse
 */
public class A238994 extends ArraySelector {

  /** Construct the sequence. */
  public A238994() {
    super(1, new ResiduePrefixSumArray(1, 1, 1, 4, 2, 2), 1, n -> new int[] {n, 5});
  }
}
