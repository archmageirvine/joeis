package irvine.oeis.a353;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A353501 Number of integer partitions of n with all parts and all multiplicities &gt; 2.
 * @author Gregory Morse
 */
public class A353501 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A353501() {
    super(0, true, p -> p[p.length - 1] > 2 && multiplicity(p, false) > 2);
  }
}
