package irvine.oeis.a316;

import irvine.oeis.partition.ReciprocalPartitionSequence;

/**
 * A316896 Number of aperiodic integer partitions of n whose reciprocal sum is 1.
 * @author Gregory Morse
 */
public class A316896 extends ReciprocalPartitionSequence {

  /** Construct the sequence. */
  public A316896() {
    super(1, 1, Target.UNIT, false, true);
  }
}
