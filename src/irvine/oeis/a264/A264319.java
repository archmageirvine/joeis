package irvine.oeis.a264;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A264319 Number T(n,k) of permutations of [n] with exactly k (possibly overlapping) occurrences of the consecutive pattern 3412; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=max(0,floor(n/2-1)), read by rows.
 * @author Gregory Morse
 */
public class A264319 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A264319() {
    super(n -> Math.max(0, n / 2 - 1), new int[] {3, 4, 1, 2});
  }
}
