package irvine.oeis.a316;

import irvine.oeis.partition.ReciprocalPartitionSequence;

/**
 * A316899 Number of integer partitions of n into relatively prime parts whose reciprocal sum is an integer.
 * @author Gregory Morse
 */
public class A316899 extends ReciprocalPartitionSequence {

  /** Construct the sequence. */
  public A316899() {
    super(1, 1, Target.INTEGER, true, false);
  }
}
