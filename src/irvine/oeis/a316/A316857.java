package irvine.oeis.a316;

import irvine.math.z.Z;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A316857 Heinz numbers of integer partitions whose reciprocal sum is the reciprocal of an integer.
 * @author Gregory Morse
 */
public class A316857 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A316857() {
    super(false, p -> A316855.reciprocalSum(p).num().equals(Z.ONE));
  }
}
