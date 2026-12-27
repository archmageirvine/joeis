package irvine.oeis.a318;

import irvine.oeis.partition.ReciprocalPartitionSequence;

/**
 * A318586 Number of integer partitions of n whose sum of reciprocals squared is the reciprocal of an integer.
 * @author Gregory Morse
 */
public class A318586 extends ReciprocalPartitionSequence {

  /** Construct the sequence. */
  public A318586() {
    super(1, 2, Target.RECIPROCAL, false, false);
  }
}
