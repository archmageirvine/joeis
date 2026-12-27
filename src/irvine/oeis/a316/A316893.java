package irvine.oeis.a316;

import irvine.oeis.partition.ReciprocalPartitionSequence;

/**
 * A316893 Number of aperiodic integer partitions of n into relatively prime parts whose reciprocal sum is 1.
 * @author Gregory Morse
 */
public class A316893 extends ReciprocalPartitionSequence {

  /** Construct the sequence. */
  public A316893() {
    super(1, 1, Target.UNIT, true, true);
  }
}
