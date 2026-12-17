package irvine.oeis.a264;

import irvine.oeis.triangle.AdjacentAscentPatterns;

/**
 * A264468 Number of permutations of [n] with exactly nine (possibly overlapping) occurrences of the generalized pattern 23-1.
 * @author Gregory Morse
 */
public class A264468 extends AdjacentAscentPatterns {

  /** Construct the sequence. */
  public A264468() {
    super(7, Position.BELOW, 9);
  }
}
