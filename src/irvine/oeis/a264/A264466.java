package irvine.oeis.a264;

import irvine.oeis.triangle.AdjacentAscentPatterns;

/**
 * A264466 Number of permutations of [n] with exactly seven (possibly overlapping) occurrences of the generalized pattern 23-1.
 * @author Gregory Morse
 */
public class A264466 extends AdjacentAscentPatterns {

  /** Construct the sequence. */
  public A264466() {
    super(6, Position.BELOW, 7);
  }
}
