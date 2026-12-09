package irvine.oeis.a240;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A240274 Number of 4Xn 0..3 arrays with no element equal to zero plus the sum of elements to its left or one plus the sum of the elements above it or one plus the sum of the elements diagonally to its northwest, modulo 4.
 * @author Gregory Morse
 */
public class A240274 extends ArraySelector {

  /** Construct the sequence. */
  public A240274() {
    super(1, new ResiduePrefixSumStrip(4, 0, 1, 1), 1, n -> new int[] {4, n});
  }
}
