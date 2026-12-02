package irvine.oeis.a231;

import irvine.oeis.ConsecutiveStepPatternSequence;

/**
 * A231210 Number T(n,k) of permutations of [n] with exactly k (possibly overlapping) occurrences of some of the consecutive patterns 123, 1432, 2431, 3421; triangle T(n,k), n&gt;=0, 0&lt;=k&lt;=max(0,n-2), read by rows.
 * @author Gregory Morse
 */
public class A231210 extends ConsecutiveStepPatternSequence {

  /** Construct the sequence. */
  public A231210() {
    super(n -> Math.max(0, n - 2), "UU", "UDD");
  }
}
