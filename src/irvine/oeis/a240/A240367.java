package irvine.oeis.a240;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A240367 Number of 4Xn 0..3 arrays with no element equal to one plus the sum of elements to its left or two plus the sum of the elements above it or two plus the sum of the elements diagonally to its northwest, modulo 4.
 * @author Gregory Morse
 */
public class A240367 extends ArraySelector {

  /** Construct the sequence. */
  public A240367() {
    super(1, new ResiduePrefixSumStrip(4, 1, 2, 2), 1, n -> new int[] {4, n});
  }
}
