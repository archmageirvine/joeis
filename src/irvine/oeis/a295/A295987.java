package irvine.oeis.a295;

import irvine.oeis.ConsecutiveStepPatternSequence;

/**
 * A295987 Number T(n,k) of permutations of [n] with exactly k (possibly overlapping) occurrences of the consecutive step patterns 010 or 101, where 1=up and 0=down; triangle T(n,k), n &gt;= 0, k = max(0, n-3), read by rows.
 * @author Gregory Morse
 */
public class A295987 extends ConsecutiveStepPatternSequence {

  /** Construct the sequence. */
  public A295987() {
    super(n -> Math.max(0, n - 3), "DUD", "UDU");
  }
}
