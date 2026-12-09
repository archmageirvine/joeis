package irvine.oeis.a239;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A239422 Number of nX4 0..3 arrays with no element equal to the sum of elements to its left or the sum of elements above it or the sum of the elements diagonally to its northwest, modulo 4.
 * @author Gregory Morse
 */
public class A239422 extends ArraySelector {

  /** Construct the sequence. */
  public A239422() {
    super(1, new ResiduePrefixSumStrip(4, 0, 0, 0), 1, n -> new int[] {n, 4});
  }
}
