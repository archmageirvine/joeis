package irvine.oeis.a240;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A240405 Number of nX6 0..3 arrays with no element equal to one plus the sum of elements to its left or three plus the sum of elements above it or zero plus the sum of the elements diagonally to its northwest, modulo 4.
 * @author Gregory Morse
 */
public class A240405 extends ArraySelector {

  /** Construct the sequence. */
  public A240405() {
    super(1, new ResiduePrefixSumStrip(4, 1, 3, 0), 1, n -> new int[] {n, 6});
  }
}
