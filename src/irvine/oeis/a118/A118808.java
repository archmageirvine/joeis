package irvine.oeis.a118;

import irvine.oeis.PartitionStatisticSequence;

/**
 * A118808 Number of partitions of n having exactly one part with multiplicity 3.
 * @author Gregory Morse
 */
public class A118808 extends PartitionStatisticSequence {

  /** Construct the sequence. */
  public A118808() {
    super(0, false, p -> true, (p, m) -> m == 3 ? 1 : 0, n -> 1);
  }
}
