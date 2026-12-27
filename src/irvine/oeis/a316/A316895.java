package irvine.oeis.a316;

import irvine.oeis.partition.ReciprocalPartitionSequence;

/**
 * A316895 Number of aperiodic integer partitions of n whose reciprocal sum is an integer.
 * @author Gregory Morse
 */
public class A316895 extends ReciprocalPartitionSequence {

  /** Construct the sequence. */
  public A316895() {
    super(1, 1, Target.INTEGER, false, true);
  }
}
