package irvine.oeis.a264;

import irvine.oeis.triangle.AdjacentAscentPatterns;

/**
 * A264457 Number of permutations of [n] with exactly eight (possibly overlapping) occurrences of the generalized pattern 12-3.
 * @author Gregory Morse
 */
public class A264457 extends AdjacentAscentPatterns {

  /** Construct the sequence. */
  public A264457() {
    super(6, Position.ABOVE, 8);
  }
}
