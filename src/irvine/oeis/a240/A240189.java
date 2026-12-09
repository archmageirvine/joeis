package irvine.oeis.a240;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A240189 Number of nX4 0..3 arrays with no element equal to zero plus the sum of elements to its left or one plus the sum of elements above it or three plus the sum of the elements diagonally to its northwest, modulo 4.
 * @author Gregory Morse
 */
public class A240189 extends ArraySelector {

  /** Construct the sequence. */
  public A240189() {
    super(1, new ResiduePrefixSumStrip(4, 0, 1, 3), 1, n -> new int[] {n, 4});
  }
}
