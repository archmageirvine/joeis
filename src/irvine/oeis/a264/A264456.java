package irvine.oeis.a264;

import irvine.oeis.triangle.AdjacentAscentPatterns;

/**
 * A264456 Number of permutations of [n] with exactly seven (possibly overlapping) occurrences of the generalized pattern 12-3.
 * @author Gregory Morse
 */
public class A264456 extends AdjacentAscentPatterns {

  /** Construct the sequence. */
  public A264456() {
    super(6, Position.ABOVE, 7);
  }
}
