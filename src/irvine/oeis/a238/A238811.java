package irvine.oeis.a238;

import irvine.oeis.ResiduePrefixSumArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A238811 Number of nX7 0..2 arrays with no element equal to one plus the sum of elements to its left or one plus the sum of elements above it, modulo 3.
 * @author Gregory Morse
 */
public class A238811 extends ArraySelector {

  /** Construct the sequence. */
  public A238811() {
    super(1, new ResiduePrefixSumArray(1, 1, 1, 3, 1, 1), 1, n -> new int[] {n, 7});
  }
}
