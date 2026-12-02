package irvine.oeis.a242;

import irvine.oeis.ConsecutiveStepPatternSequence;

/**
 * A242819 Number T(n,k) of permutations of [n] with exactly k occurrences of the consecutive step pattern up, down, down; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=max(0,floor((n-1)/3)), read by rows.
 * @author Gregory Morse
 */
public class A242819 extends ConsecutiveStepPatternSequence {

  /** Construct the sequence. */
  public A242819() {
    super(n -> Math.max(0, (n - 1) / 3), "UDD");
  }
}
