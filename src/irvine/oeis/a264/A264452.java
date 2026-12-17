package irvine.oeis.a264;

import irvine.oeis.triangle.AdjacentAscentPatterns;

/**
 * A264452 Number of permutations of [n] with exactly three (possibly overlapping) occurrences of the generalized pattern 12-3.
 * @author Gregory Morse
 */
public class A264452 extends AdjacentAscentPatterns {

  /** Construct the sequence. */
  public A264452() {
    super(4, Position.ABOVE, 3);
  }
}
