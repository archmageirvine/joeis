package irvine.oeis.a325;

import irvine.math.q.Q;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A325619 Heinz numbers of integer partitions whose reciprocal factorial sum is 1.
 * @author Gregory Morse
 */
public class A325619 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325619() {
    super(false, p -> p.length == 1 ? p[0] == 1 : p[0] <= p.length && reciprocalFactorialSum(p).equals(Q.ONE));
  }
}
