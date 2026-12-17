package irvine.oeis.a287;

import irvine.oeis.triangle.AdjacentAscentPatterns;

/**
 * A287328 Number of permutations of [n] with exactly n (possibly overlapping) occurrences of the generalized pattern 13-2 (alternatively: 2-13, 2-31, or 31-2).
 * @author Gregory Morse
 */
public class A287328 extends AdjacentAscentPatterns {

  /** Construct the sequence. */
  public A287328() {
    super(0, Position.BETWEEN, DIAGONAL);
  }
}
