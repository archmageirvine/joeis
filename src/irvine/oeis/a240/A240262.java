package irvine.oeis.a240;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A240262 Number of 3 X n 0..3 arrays with no element equal to one plus the sum of elements to its left or one plus the sum of the elements above it or one plus the sum of the elements diagonally to its northwest or one plus the sum of the elements antidiagonally to its northeast, modulo 4.
 * @author Gregory Morse
 */
public class A240262 extends ArraySelector {

  /** Construct the sequence. */
  public A240262() {
    super(1, new ResiduePrefixSumStrip(4, 1, 1, 1, 1), 1, n -> new int[] {3, n});
  }
}
