package irvine.oeis.a227;

import irvine.oeis.ConsecutiveStepPatternSequence;

/**
 * A227884 Number T(n,k) of permutations of [n] with exactly k (possibly overlapping) occurrences of the consecutive step pattern up, down, up; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=max(0,floor(n/2)-1), read by rows.
 * @author Gregory Morse
 */
public class A227884 extends ConsecutiveStepPatternSequence {

  /** Construct the sequence. */
  public A227884() {
    super(n -> Math.max(0, n / 2 - 1), "UDU");
  }
}
