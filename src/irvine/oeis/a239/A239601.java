package irvine.oeis.a239;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A239601 Number of 3 X n 0..3 arrays with no element equal to zero plus the sum of elements to its left or one plus the sum of the elements above it or one plus the sum of the elements diagonally to its northwest or one plus the sum of the elements antidiagonally to its northeast, modulo 4.
 * @author Gregory Morse
 */
public class A239601 extends ArraySelector {

  /** Construct the sequence. */
  public A239601() {
    super(1, new ResiduePrefixSumStrip(4, 0, 1, 1, 1), 1, n -> new int[] {3, n});
  }
}
