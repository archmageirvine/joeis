package irvine.oeis.a363;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A363947
 * @author Gregory Morse
 */
public class A363947 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A363947() {
    super(0, false, p -> 2 * sum(p) < 3L * p.length);
  }
}
