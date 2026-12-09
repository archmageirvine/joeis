package irvine.oeis.a240;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A240419 Number of n X 3 0..3 arrays with no element equal to two plus the sum of elements to its left or two plus the sum of elements above it or two plus the sum of the elements diagonally to its northwest, modulo 4.
 * @author Gregory Morse
 */
public class A240419 extends ArraySelector {

  /** Construct the sequence. */
  public A240419() {
    super(1, new ResiduePrefixSumStrip(4, 2, 2, 2), 1, n -> new int[] {n, 3});
  }
}
