package irvine.oeis.a239;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A239142
 * @author Gregory Morse
 */
public class A239142 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A239142() {
    super(1, false, p -> strict(p) && deviation(p, 1) > 0);
  }
}
