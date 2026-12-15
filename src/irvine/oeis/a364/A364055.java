package irvine.oeis.a364;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A364055
 * @author Gregory Morse
 */
public class A364055 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A364055() {
    super(0, true, p -> (long) p.length * p.length == sum(p));
  }
}
