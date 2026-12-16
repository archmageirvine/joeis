package irvine.oeis.a357;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A357487 Number of integer partitions of n with the same length as reverse-alternating sum.
 * @author Gregory Morse
 */
public class A357487 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A357487() {
    super(0, true, p -> (p.length & 1) != 0 && alternating(p) == p.length);
  }
}
