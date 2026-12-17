package irvine.oeis.a264;

import irvine.oeis.triangle.AdjacentAscentPatterns;

/**
 * A264455 Number of permutations of [n] with exactly six (possibly overlapping) occurrences of the generalized pattern 12-3.
 * @author Gregory Morse
 */
public class A264455 extends AdjacentAscentPatterns {

  /** Construct the sequence. */
  public A264455() {
    super(5, Position.ABOVE, 6);
  }
}
