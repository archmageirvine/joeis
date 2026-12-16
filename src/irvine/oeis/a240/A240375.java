package irvine.oeis.a240;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A240375 Number of n X 6 0..3 arrays with no element equal to one plus the sum of elements to its left or one plus the sum of elements above it or zero plus the sum of the elements diagonally to its northwest, modulo 4.
 * @author Gregory Morse
 */
public class A240375 extends ArraySelector {

  /** Construct the sequence. */
  public A240375() {
    super(1, new ResiduePrefixSumStrip(4, 1, 1, 0), 1, n -> new int[] {n, 6});
  }
}
