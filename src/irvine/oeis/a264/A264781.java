package irvine.oeis.a264;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A264781 Number T(n,k) of permutations of [n] with exactly k (possibly overlapping) occurrences of the consecutive pattern 45321; triangle T(n,k), n &gt;= 0, 0 &lt;= k &lt;= max(0, floor((n-1)/4)), read by rows.
 * @author Gregory Morse
 */
public class A264781 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A264781() {
    super(n -> Math.max(0, (n - 1) / 4), new int[] {4, 5, 3, 2, 1});
  }
}
