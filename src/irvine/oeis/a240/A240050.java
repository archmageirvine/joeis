package irvine.oeis.a240;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A240050 Number of 5 X n 0..3 arrays with no element equal to zero plus the sum of elements to its left or zero plus the sum of the elements above it or zero plus the sum of the elements diagonally to its northwest or one plus the sum of the elements antidiagonally to its northeast, modulo 4.
 * @author Gregory Morse
 */
public class A240050 extends ArraySelector {

  /** Construct the sequence. */
  public A240050() {
    super(1, new ResiduePrefixSumStrip(4, 0, 0, 0, 1), 1, n -> new int[] {5, n});
  }
}
