package irvine.oeis.a316;

import irvine.oeis.partition.ReciprocalPartitionSequence;

/**
 * A316854 Number of integer partitions of n whose reciprocal sum is the reciprocal of an integer.
 * @author Gregory Morse
 */
public class A316854 extends ReciprocalPartitionSequence {

  /** Construct the sequence. */
  public A316854() {
    super(1, 1, Target.RECIPROCAL, false, false);
  }
}
