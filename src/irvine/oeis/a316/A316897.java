package irvine.oeis.a316;

import irvine.oeis.partition.ReciprocalPartitionSequence;

/**
 * A316897 Number of integer partitions of n into relatively prime parts whose reciprocal sum is 1.
 * @author Gregory Morse
 */
public class A316897 extends ReciprocalPartitionSequence {

  /** Construct the sequence. */
  public A316897() {
    super(1, 1, Target.UNIT, true, false);
  }
}
