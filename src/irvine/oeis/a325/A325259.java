package irvine.oeis.a325;

import irvine.math.partition.PartitionUtils;
import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PartitionFrequencies;

/**
 * A325259 Numbers with one fewer distinct prime exponents than distinct prime factors.
 * @author Gregory Morse
 */
public class A325259 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325259() {
    super(false, p -> PartitionFrequencies.distinctCounts(p) + 1 == PartitionUtils.distinctCount(p));
  }
}
