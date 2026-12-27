package irvine.oeis.a316;

import irvine.oeis.partition.ReciprocalPartitionSequence;

/**
 * A316891 Number of aperiodic integer partitions of n into relatively prime parts whose reciprocal sum is an integer.
 * @author Gregory Morse
 */
public class A316891 extends ReciprocalPartitionSequence {

  /** Construct the sequence. */
  public A316891() {
    super(1, 1, Target.INTEGER, true, true);
  }
}
