package irvine.oeis.a357;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A357709 Number of integer partitions of n whose length is twice their alternating sum.
 * @author Gregory Morse
 */
public class A357709 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A357709() {
    super(0, true, p -> 2 * alternating(p) == p.length);
  }
}
