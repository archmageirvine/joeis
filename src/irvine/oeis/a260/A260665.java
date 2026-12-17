package irvine.oeis.a260;

import irvine.oeis.triangle.AdjacentAscentPatterns;

/**
 * A260665 Number T(n,k) of permutations of [n] with exactly k (possibly overlapping) occurrences of the generalized pattern 12-3; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=(n-1)*(n-2)/2-[n=0], read by rows.
 * @author Gregory Morse
 */
public class A260665 extends AdjacentAscentPatterns {

  /** Construct the sequence. */
  public A260665() {
    super(0, Position.ABOVE, ROWS);
  }
}
