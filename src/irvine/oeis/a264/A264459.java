package irvine.oeis.a264;

import irvine.oeis.triangle.AdjacentAscentPatterns;

/**
 * A264459 Number of permutations of [n] with exactly ten (possibly overlapping) occurrences of the generalized pattern 12-3.
 * @author Gregory Morse
 */
public class A264459 extends AdjacentAscentPatterns {

  /** Construct the sequence. */
  public A264459() {
    super(6, Position.ABOVE, 10);
  }
}
