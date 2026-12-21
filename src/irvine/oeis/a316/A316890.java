package irvine.oeis.a316;

import irvine.math.q.Q;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A316890 Heinz numbers of integer partitions into relatively prime parts whose reciprocal sum is 1.
 * @author Gregory Morse
 */
public class A316890 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A316890() {
    super(false, p -> A316888.coprime(p) && A316855.reciprocalSum(p).equals(Q.ONE));
  }
}
