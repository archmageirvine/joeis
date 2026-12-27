package irvine.oeis.a318;

import irvine.oeis.MultisetPartitionStatistics;

/**
 * A318562 Number of combinatory separations of strongly normal multisets of weight n with strongly normal parts.
 * @author Gregory Morse
 */
public class A318562 extends MultisetPartitionStatistics {

  /** Construct the sequence. */
  public A318562() {
    super(1, Statistic.STRONG_TYPES, false);
  }
}
