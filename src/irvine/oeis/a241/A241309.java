package irvine.oeis.a241;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A241309 Number of 4Xn 0..3 arrays with no element equal to zero plus the sum of elements to its left or one plus the sum of the elements above it or zero plus the sum of the elements diagonally to its northwest or zero plus the sum of the elements antidiagonally to its northeast, modulo 4.
 * @author Gregory Morse
 */
public class A241309 extends ArraySelector {

  /** Construct the sequence. */
  public A241309() {
    super(1, new ResiduePrefixSumStrip(4, 0, 1, 0, 0), 1, n -> new int[] {4, n});
  }
}
