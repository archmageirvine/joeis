package irvine.oeis.a230;

import irvine.oeis.ConsecutiveStepPatternSequence;

/**
 * A230797 Number T(n,k) of permutations of [n] with exactly k (possibly overlapping) occurrences of the consecutive step pattern up, down, up, down; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=max(0,floor((n-3)/2)), read by rows.
 * @author Gregory Morse
 */
public class A230797 extends ConsecutiveStepPatternSequence {

  /** Construct the sequence. */
  public A230797() {
    super(n -> Math.max(0, (n - 3) / 2), "UDUD");
  }
}
