package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325235 Heinz numbers of integer partitions with Dyson rank 1 or -1.
 * @author Gregory Morse
 */
public class A325235 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325235() {
    super(false, p -> Math.abs(rank(p)) == 1);
  }
}
