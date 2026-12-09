package irvine.oeis.a240;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A240379 Number of n X 4 0..3 arrays with no element equal to zero plus the sum of elements to its left or two plus the sum of elements above it or zero plus the sum of the elements diagonally to its northwest, modulo 4.
 * @author Gregory Morse
 */
public class A240379 extends ArraySelector {

  /** Construct the sequence. */
  public A240379() {
    super(1, new ResiduePrefixSumStrip(4, 0, 2, 0), 1, n -> new int[] {n, 4});
  }
}
