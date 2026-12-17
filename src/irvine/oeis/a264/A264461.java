package irvine.oeis.a264;

import irvine.oeis.triangle.AdjacentAscentPatterns;

/**
 * A264461 Number of permutations of [n] with exactly two (possibly overlapping) occurrences of the generalized pattern 23-1.
 * @author Gregory Morse
 */
public class A264461 extends AdjacentAscentPatterns {

  /** Construct the sequence. */
  public A264461() {
    super(4, Position.BELOW, 2);
  }
}
