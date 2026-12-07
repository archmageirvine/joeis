package irvine.oeis.a231;

import irvine.oeis.ConsecutiveStepPatternSequence;

/**
 * A231384 Number T(n,k) of permutations of [n] with exactly k (possibly overlapping) occurrences of some of the consecutive step patterns UUD, UDU, DUU (U=up, D=down); triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=max(0,n-3), read by rows.
 * @author Gregory Morse
 */
public class A231384 extends ConsecutiveStepPatternSequence {

  /** Construct the sequence. */
  public A231384() {
    super(n -> Math.max(0, n - 3), "UUD", "UDU", "DUU");
  }
}
