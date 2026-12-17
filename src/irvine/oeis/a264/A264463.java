package irvine.oeis.a264;

import irvine.oeis.triangle.AdjacentAscentPatterns;

/**
 * A264463 Number of permutations of [n] with exactly four (possibly overlapping) occurrences of the generalized pattern 23-1.
 * @author Gregory Morse
 */
public class A264463 extends AdjacentAscentPatterns {

  /** Construct the sequence. */
  public A264463() {
    super(5, Position.BELOW, 4);
  }
}
