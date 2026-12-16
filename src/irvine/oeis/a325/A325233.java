package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325233 Heinz numbers of integer partitions with Dyson rank 1.
 * @author Gregory Morse
 */
public class A325233 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325233() {
    super(false, p -> rank(p) == 1);
  }
}
