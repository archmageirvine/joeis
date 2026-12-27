package irvine.oeis.a318;

import irvine.oeis.partition.ReciprocalPartitionSequence;

/**
 * A318585 Number of integer partitions of n whose sum of reciprocals squared is an integer.
 * @author Gregory Morse
 */
public class A318585 extends ReciprocalPartitionSequence {

  /** Construct the sequence. */
  public A318585() {
    super(1, 2, Target.INTEGER, false, false);
  }
}
