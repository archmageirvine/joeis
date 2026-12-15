package irvine.oeis.a359;

import irvine.oeis.PartitionStatisticsSequence;

/**
 * A359906
 * @author Gregory Morse
 */
public class A359906 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A359906() {
    super(1, false, p -> sum(p) % p.length == 0 && (median2(p) & 1) == 0);
  }
}
