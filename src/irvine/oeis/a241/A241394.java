package irvine.oeis.a241;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A241394 Number of n X 4 0..3 arrays with no element equal to zero plus the sum of elements to its left or one plus the sum of elements above it or zero plus the sum of the elements diagonally to its northwest or one plus the sum of the elements antidiagonally to its northeast, modulo 4.
 * @author Gregory Morse
 */
public class A241394 extends ArraySelector {

  /** Construct the sequence. */
  public A241394() {
    super(1, new ResiduePrefixSumStrip(4, 0, 1, 0, 1), 1, n -> new int[] {n, 4});
  }
}
