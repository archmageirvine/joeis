package irvine.oeis.a264;

import irvine.oeis.triangle.AdjacentAscentPatterns;

/**
 * A264458 Number of permutations of [n] with exactly nine (possibly overlapping) occurrences of the generalized pattern 12-3.
 * @author Gregory Morse
 */
public class A264458 extends AdjacentAscentPatterns {

  /** Construct the sequence. */
  public A264458() {
    super(6, Position.ABOVE, 9);
  }
}
