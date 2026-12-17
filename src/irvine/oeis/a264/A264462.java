package irvine.oeis.a264;

import irvine.oeis.triangle.AdjacentAscentPatterns;

/**
 * A264462 Number of permutations of [n] with exactly three (possibly overlapping) occurrences of the generalized pattern 23-1.
 * @author Gregory Morse
 */
public class A264462 extends AdjacentAscentPatterns {

  /** Construct the sequence. */
  public A264462() {
    super(5, Position.BELOW, 3);
  }
}
