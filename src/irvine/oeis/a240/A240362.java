package irvine.oeis.a240;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A240362 Number of nX5 0..3 arrays with no element equal to one plus the sum of elements to its left or two plus the sum of elements above it or two plus the sum of the elements diagonally to its northwest, modulo 4.
 * @author Gregory Morse
 */
public class A240362 extends ArraySelector {

  /** Construct the sequence. */
  public A240362() {
    super(1, new ResiduePrefixSumStrip(4, 1, 2, 2), 1, n -> new int[] {n, 5});
  }
}
