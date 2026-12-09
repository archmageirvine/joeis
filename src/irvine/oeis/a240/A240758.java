package irvine.oeis.a240;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A240758 Number of nX4 0..3 arrays with no element equal to one plus the sum of elements to its left or zero plus the sum of elements above it or zero plus the sum of the elements diagonally to its northwest or zero plus the sum of the elements antidiagonally to its northeast, modulo 4.
 * @author Gregory Morse
 */
public class A240758 extends ArraySelector {

  /** Construct the sequence. */
  public A240758() {
    super(1, new ResiduePrefixSumStrip(4, 1, 0, 0, 0), 1, n -> new int[] {n, 4});
  }
}
