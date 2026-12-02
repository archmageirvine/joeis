package irvine.oeis.a230;

import irvine.oeis.ConsecutiveStepPatternSequence;

/**
 * A230695 Number T(n,k) of permutations of [n] with exactly k (possibly overlapping) occurrences of the consecutive step pattern up, down, down, up; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=max(0,floor((n-2)/3)), read by rows.
 * @author Gregory Morse
 */
public class A230695 extends ConsecutiveStepPatternSequence {

  /** Construct the sequence. */
  public A230695() {
    super(n -> Math.max(0, (n - 2) / 3), "UDDU");
  }
}
