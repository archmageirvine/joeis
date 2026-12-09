package irvine.oeis.a240;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A240245 Number of nX3 0..3 arrays with no element equal to the sum of elements to its left or the sum of elements above it or the sum of the elements diagonally to its northwest or the sum of the elements antidiagonally to its northeast, modulo 4.
 * @author Gregory Morse
 */
public class A240245 extends ArraySelector {

  /** Construct the sequence. */
  public A240245() {
    super(1, new ResiduePrefixSumStrip(4, 0, 0, 0, 0), 1, n -> new int[] {n, 3});
  }
}
