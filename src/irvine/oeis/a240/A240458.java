package irvine.oeis.a240;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A240458 Number of nX4 0..3 arrays with no element equal to one plus the sum of elements to its left or three plus the sum of elements above it or one plus the sum of the elements diagonally to its northwest, modulo 4.
 * @author Gregory Morse
 */
public class A240458 extends ArraySelector {

  /** Construct the sequence. */
  public A240458() {
    super(1, new ResiduePrefixSumStrip(4, 1, 3, 1), 1, n -> new int[] {n, 4});
  }
}
