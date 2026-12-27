package irvine.oeis.a318;

import irvine.oeis.partition.ReciprocalPartitionSequence;

/**
 * A318584 Number of integer partitions of n whose sum of reciprocals squared is 1.
 * @author Gregory Morse
 */
public class A318584 extends ReciprocalPartitionSequence {

  /** Construct the sequence. */
  public A318584() {
    super(0, 2, Target.UNIT, false, false);
  }
}
