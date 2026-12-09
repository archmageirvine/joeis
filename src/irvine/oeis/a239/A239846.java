package irvine.oeis.a239;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A239846 Number of nX4 0..3 arrays with no element equal to one plus the sum of elements to its left or one plus the sum of elements above it or two plus the sum of the elements diagonally to its northwest, modulo 4.
 * @author Gregory Morse
 */
public class A239846 extends ArraySelector {

  /** Construct the sequence. */
  public A239846() {
    super(1, new ResiduePrefixSumStrip(4, 1, 1, 2), 1, n -> new int[] {n, 4});
  }
}
