package irvine.oeis.a316;

import irvine.math.q.Q;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A316889 Heinz numbers of aperiodic integer partitions whose reciprocal sum is 1.
 * @author Gregory Morse
 */
public class A316889 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A316889() {
    super(false, p -> A316888.aperiodic(p) && A316855.reciprocalSum(p).equals(Q.ONE));
  }
}
