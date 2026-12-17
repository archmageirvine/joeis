package irvine.oeis.a264;

import irvine.oeis.triangle.AdjacentAscentPatterns;

/**
 * A264496 Number of permutations of [n] with exactly nine (possibly overlapping) occurrences of the generalized pattern 13-2.
 * @author Gregory Morse
 */
public class A264496 extends AdjacentAscentPatterns {

  /** Construct the sequence. */
  public A264496() {
    super(7, Position.BETWEEN, 9);
  }
}
