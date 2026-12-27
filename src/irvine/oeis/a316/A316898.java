package irvine.oeis.a316;

import irvine.oeis.partition.ReciprocalPartitionSequence;

/**
 * A316898 Number of integer partitions of n into relatively prime parts whose reciprocal sum is the reciprocal of an integer.
 * @author Gregory Morse
 */
public class A316898 extends ReciprocalPartitionSequence {

  /** Construct the sequence. */
  public A316898() {
    super(1, 1, Target.RECIPROCAL, true, false);
  }
}
