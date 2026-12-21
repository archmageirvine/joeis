package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325779 Heinz numbers of integer partitions for which every restriction to a subinterval has a different sum.
 * @author Gregory Morse
 */
public class A325779 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325779() {
    super(true, p -> A325763.sums(p, true, true) >= 0);
  }
}
