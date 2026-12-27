package irvine.oeis.a325;

import irvine.oeis.partition.ReciprocalPartitionSequence;

/**
 * A325622 Number of integer partitions of n whose reciprocal factorial sum is the reciprocal of an integer.
 * @author Gregory Morse
 */
public class A325622 extends ReciprocalPartitionSequence {

  /** Construct the sequence. */
  public A325622() {
    super(1, 0, Target.RECIPROCAL, false, false);
  }
}
