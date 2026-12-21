package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PartitionFrequencies;

/**
 * A325261 Numbers whose omega-sequence does not cover an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A325261 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325261() {
    super(false, p -> !PartitionFrequencies.initial(PartitionFrequencies.omega(p)));
  }
}
