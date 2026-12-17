package irvine.oeis.a264;

import irvine.oeis.triangle.AdjacentAscentPatterns;

/**
 * A264460 Number of permutations of [n] with exactly one occurrence of the generalized pattern 23-1.
 * @author Gregory Morse
 */
public class A264460 extends AdjacentAscentPatterns {

  /** Construct the sequence. */
  public A264460() {
    super(3, Position.BELOW, 1);
  }
}
