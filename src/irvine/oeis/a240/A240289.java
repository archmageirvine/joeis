package irvine.oeis.a240;

import irvine.oeis.ResiduePrefixSumStrip;
import irvine.oeis.triangle.ArraySelector;

/**
 * A240289 Number of 6 X n 0..3 arrays with no element equal to one plus the sum of elements to its left or two plus the sum of the elements above it or zero plus the sum of the elements diagonally to its northwest, modulo 4.
 * @author Gregory Morse
 */
public class A240289 extends ArraySelector {

  /** Construct the sequence. */
  public A240289() {
    super(1, new ResiduePrefixSumStrip(4, 1, 2, 0), 1, n -> new int[] {6, n});
  }
}
