package irvine.oeis.a239;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A239983 Number of nX5 0..3 arrays with no element equal to zero plus the sum of elements to its left or two plus the sum of elements above it or one plus the sum of the elements diagonally to its northwest, modulo 4.
 * @author Gregory Morse
 */
public class A239983 extends ArraySelector {

  /** Construct the sequence. */
  public A239983() {
    super(1, new ResiduePrefixSumStrip(4, 0, 2, 1), 1, n -> new int[] {n, 5});
  }
}
