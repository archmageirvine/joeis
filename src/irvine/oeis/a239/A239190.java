package irvine.oeis.a239;

import irvine.oeis.ResiduePrefixSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A239190 Number of nX4 0..4 arrays with no element equal to the sum of elements to its left or the sum of elements above it, modulo 5.
 * @author Gregory Morse
 */
public class A239190 extends ArraySelector {

  /** Construct the sequence. */
  public A239190() {
    super(1, new ResiduePrefixSumArray(1, 1, 1, 5, 0, 0), 1, n -> new int[] {n, 4});
  }
}
