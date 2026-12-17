package irvine.oeis.a264;

import irvine.oeis.triangle.AdjacentAscentPatterns;

/**
 * A264467 Number of permutations of [n] with exactly eight (possibly overlapping) occurrences of the generalized pattern 23-1.
 * @author Gregory Morse
 */
public class A264467 extends AdjacentAscentPatterns {

  /** Construct the sequence. */
  public A264467() {
    super(7, Position.BELOW, 8);
  }
}
