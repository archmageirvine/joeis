package irvine.oeis.a364;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A364059
 * @author Gregory Morse
 */
public class A364059 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A364059() {
    super(0, false, p -> 2 * sum(p) >= 3L * p.length);
  }
}
