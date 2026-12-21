package irvine.oeis.a318;

import irvine.math.q.Q;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A318588 Heinz numbers of integer partitions whose sum of reciprocals squared is an integer.
 * @author Gregory Morse
 */
public class A318588 extends HeinzPartitionSequence {

  static Q reciprocalSquares(final int[] p) {
    Q s = Q.ZERO;
    for (final int k : p) {
      s = s.add(new Q(1, (long) k * k));
    }
    return s;
  }

  /** Construct the sequence. */
  public A318588() {
    super(true, p -> reciprocalSquares(p).isInteger());
  }
}
