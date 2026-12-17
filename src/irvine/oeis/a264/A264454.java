package irvine.oeis.a264;

import irvine.oeis.triangle.AdjacentAscentPatterns;

/**
 * A264454 Number of permutations of [n] with exactly five (possibly overlapping) occurrences of the generalized pattern 12-3.
 * @author Gregory Morse
 */
public class A264454 extends AdjacentAscentPatterns {

  /** Construct the sequence. */
  public A264454() {
    super(5, Position.ABOVE, 5);
  }
}
