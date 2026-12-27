package irvine.oeis.a316;

import irvine.oeis.partition.ReciprocalPartitionSequence;

/**
 * A316894 Number of aperiodic integer partitions of n whose reciprocal sum is the reciprocal of an integer.
 * @author Gregory Morse
 */
public class A316894 extends ReciprocalPartitionSequence {

  /** Construct the sequence. */
  public A316894() {
    super(1, 1, Target.RECIPROCAL, false, true);
  }
}
