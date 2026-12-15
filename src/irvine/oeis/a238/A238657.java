package irvine.oeis.a238;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A238657
 * @author Gregory Morse
 */
public class A238657 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A238657() {
    super(1, false, p -> deviation(p, 5) > 0);
  }
}
