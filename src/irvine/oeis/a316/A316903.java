package irvine.oeis.a316;

import irvine.math.z.Z;
import irvine.oeis.HeinzPartitionSequence;

/**
 * A316903 Heinz numbers of aperiodic integer partitions whose reciprocal sum is the reciprocal of an integer.
 * @author Gregory Morse
 */
public class A316903 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A316903() {
    super(false, p -> A316888.aperiodic(p) && A316855.reciprocalSum(p).num().equals(Z.ONE));
  }
}
