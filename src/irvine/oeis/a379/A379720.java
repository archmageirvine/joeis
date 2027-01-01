package irvine.oeis.a379;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A379720 Except a(0)=1 and a(4)=0, number of integer partitions of n with no 1's and at least two parts.
 * @author Gregory Morse
 */
public class A379720 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A379720() {
    super(0, true, p -> p[p.length - 1] > 1 && p.length >= 2 && !(p.length == 2 && p[0] == 2));
  }
}
