package irvine.oeis.a264;

import irvine.oeis.triangle.AdjacentAscentPatterns;

/**
 * A264453 Number of permutations of [n] with exactly four (possibly overlapping) occurrences of the generalized pattern 12-3.
 * @author Gregory Morse
 */
public class A264453 extends AdjacentAscentPatterns {

  /** Construct the sequence. */
  public A264453() {
    super(5, Position.ABOVE, 4);
  }
}
