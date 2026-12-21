package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PartitionFrequencies;

/**
 * A325270 Numbers with 1 fewer distinct prime exponents than (not necessarily distinct) prime factors.
 * @author Gregory Morse
 */
public class A325270 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325270() {
    super(false, p -> PartitionFrequencies.distinctCounts(p) + 1 == p.length);
  }
}
