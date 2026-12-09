package irvine.oeis.a240;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A240253 Number of 4Xn 0..3 arrays with no element equal to the sum of elements to its left or the sum of the elements above it or the sum of the elements diagonally to its northwest or the sum of the elements antidiagonally to its northeast, modulo 4.
 * @author Gregory Morse
 */
public class A240253 extends ArraySelector {

  /** Construct the sequence. */
  public A240253() {
    super(1, new ResiduePrefixSumStrip(4, 0, 0, 0, 0), 1, n -> new int[] {4, n});
  }
}
