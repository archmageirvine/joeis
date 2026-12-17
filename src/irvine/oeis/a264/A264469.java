package irvine.oeis.a264;

import irvine.oeis.triangle.AdjacentAscentPatterns;

/**
 * A264469 Number of permutations of [n] with exactly ten (possibly overlapping) occurrences of the generalized pattern 23-1.
 * @author Gregory Morse
 */
public class A264469 extends AdjacentAscentPatterns {

  /** Construct the sequence. */
  public A264469() {
    super(7, Position.BELOW, 10);
  }
}
