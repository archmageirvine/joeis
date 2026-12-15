package irvine.oeis.a238;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A238617
 * @author Gregory Morse
 */
public class A238617 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A238617() {
    super(1, false, p -> deviation(p, 1) <= 0);
  }
}
