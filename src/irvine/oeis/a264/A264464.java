package irvine.oeis.a264;

import irvine.oeis.triangle.AdjacentAscentPatterns;

/**
 * A264464 Number of permutations of [n] with exactly five (possibly overlapping) occurrences of the generalized pattern 23-1.
 * @author Gregory Morse
 */
public class A264464 extends AdjacentAscentPatterns {

  /** Construct the sequence. */
  public A264464() {
    super(6, Position.BELOW, 5);
  }
}
