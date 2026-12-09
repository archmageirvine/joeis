package irvine.oeis.a240;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A240414 Number of 3Xn 0..3 arrays with no element equal to zero plus the sum of elements to its left or one plus the sum of the elements above it or zero plus the sum of the elements diagonally to its northwest, modulo 4.
 * @author Gregory Morse
 */
public class A240414 extends ArraySelector {

  /** Construct the sequence. */
  public A240414() {
    super(1, new ResiduePrefixSumStrip(4, 0, 1, 0), 1, n -> new int[] {3, n});
  }
}
