package irvine.oeis.a316;

import irvine.math.q.Q;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A316855 Heinz numbers of integer partitions whose reciprocal sum is 1.
 * @author Gregory Morse
 */
public class A316855 extends HeinzPartitionSequence {

  static Q reciprocalSum(final int[] p) {
    Q s = Q.ZERO;
    for (final int k : p) {
      s = s.add(new Q(1, k));
    }
    return s;
  }

  /** Construct the sequence. */
  public A316855() {
    super(false, p -> reciprocalSum(p).equals(Q.ONE));
  }
}
