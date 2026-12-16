package irvine.oeis.a240;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A240346 Number of nX6 0..3 arrays with no element equal to one plus the sum of elements to its left or one plus the sum of elements above it or three plus the sum of the elements diagonally to its northwest, modulo 4.
 * @author Gregory Morse
 */
public class A240346 extends ArraySelector {

  /** Construct the sequence. */
  public A240346() {
    super(1, new ResiduePrefixSumStrip(4, 1, 1, 3), 1, n -> new int[] {n, 6});
  }
}
