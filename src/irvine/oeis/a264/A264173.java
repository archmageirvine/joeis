package irvine.oeis.a264;

import irvine.oeis.ConsecutivePatternSequence;

/**
 * A264173 Number T(n,k) of permutations of [n] with exactly k (possibly overlapping) occurrences of the consecutive pattern 1324; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=max(0,floor(n/2-1)), read by rows.
 * @author Gregory Morse
 */
public class A264173 extends ConsecutivePatternSequence {

  /** Construct the sequence. */
  public A264173() {
    super(n -> Math.max(0, n / 2 - 1), new int[] {1, 3, 2, 4});
  }
}
