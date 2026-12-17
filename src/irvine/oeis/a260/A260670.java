package irvine.oeis.a260;

import irvine.oeis.triangle.AdjacentAscentPatterns;

/**
 * A260670 Number T(n,k) of permutations of [n] with exactly k (possibly overlapping) occurrences of the generalized pattern 23-1; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=A125811(n)-1, read by rows.
 * @author Gregory Morse
 */
public class A260670 extends AdjacentAscentPatterns {

  /** Construct the sequence. */
  public A260670() {
    super(0, Position.BELOW, ROWS);
  }
}
