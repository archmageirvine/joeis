package irvine.oeis.a264;

import irvine.oeis.triangle.AdjacentAscentPatterns;

/**
 * A264465 Number of permutations of [n] with exactly six (possibly overlapping) occurrences of the generalized pattern 23-1.
 * @author Gregory Morse
 */
public class A264465 extends AdjacentAscentPatterns {

  /** Construct the sequence. */
  public A264465() {
    super(6, Position.BELOW, 6);
  }
}
