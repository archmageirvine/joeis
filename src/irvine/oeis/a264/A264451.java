package irvine.oeis.a264;

import irvine.oeis.triangle.AdjacentAscentPatterns;

/**
 * A264451 Number of permutations of [n] with exactly two (possibly overlapping) occurrences of the generalized pattern 12-3.
 * @author Gregory Morse
 */
public class A264451 extends AdjacentAscentPatterns {

  /** Construct the sequence. */
  public A264451() {
    super(4, Position.ABOVE, 2);
  }
}
