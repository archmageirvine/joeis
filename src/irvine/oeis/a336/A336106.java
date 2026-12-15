package irvine.oeis.a336;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A336106
 * @author Gregory Morse
 */
public class A336106 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A336106() {
    super(0, true, p -> 2L * p[0] <= sum(p) + 1);
  }
}
