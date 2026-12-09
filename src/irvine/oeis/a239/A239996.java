package irvine.oeis.a239;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A239996 Number of n X 3 0..3 arrays with no element equal to one plus the sum of elements to its left or two plus the sum of elements above it or one plus the sum of the elements diagonally to its northwest, modulo 4.
 * @author Gregory Morse
 */
public class A239996 extends ArraySelector {

  /** Construct the sequence. */
  public A239996() {
    super(1, new ResiduePrefixSumStrip(4, 1, 2, 1), 1, n -> new int[] {n, 3});
  }
}
