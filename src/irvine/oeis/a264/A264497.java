package irvine.oeis.a264;

import irvine.oeis.triangle.AdjacentAscentPatterns;

/**
 * A264497 Number of permutations of [n] with exactly ten (possibly overlapping) occurrences of the generalized pattern 13-2.
 * @author Gregory Morse
 */
public class A264497 extends AdjacentAscentPatterns {

  /** Construct the sequence. */
  public A264497() {
    super(8, Position.BETWEEN, 10);
  }
}
