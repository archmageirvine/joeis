package irvine.oeis.a241;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A241279 Number of n X 3 0..3 arrays with no element equal to one plus the sum of elements to its left or zero plus the sum of elements above it or one plus the sum of the elements diagonally to its northwest or one plus the sum of the elements antidiagonally to its northeast, modulo 4.
 * @author Gregory Morse
 */
public class A241279 extends ArraySelector {

  /** Construct the sequence. */
  public A241279() {
    super(1, new ResiduePrefixSumStrip(4, 1, 0, 1, 1), 1, n -> new int[] {n, 3});
  }
}
