package irvine.oeis.a239;

import irvine.oeis.ResiduePrefixSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A239191 Number of n X 5 0..4 arrays with no element equal to the sum of elements to its left or the sum of elements above it, modulo 5.
 * @author Gregory Morse
 */
public class A239191 extends ArraySelector {

  /** Construct the sequence. */
  public A239191() {
    super(1, new ResiduePrefixSumArray(1, 1, 1, 5, 0, 0), 1, n -> new int[] {n, 5});
  }
}
