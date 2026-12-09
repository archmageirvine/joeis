package irvine.oeis.a240;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A240325 Number of n X 5 0..3 arrays with no element equal to zero plus the sum of elements to its left or zero plus the sum of elements above it or one plus the sum of the elements diagonally to its northwest, modulo 4.
 * @author Gregory Morse
 */
public class A240325 extends ArraySelector {

  /** Construct the sequence. */
  public A240325() {
    super(1, new ResiduePrefixSumStrip(4, 0, 0, 1), 1, n -> new int[] {n, 5});
  }
}
