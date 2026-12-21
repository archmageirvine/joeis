package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PartitionFrequencies;

/**
 * A325251 Numbers whose omega-sequence covers an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A325251 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325251() {
    super(true, p -> PartitionFrequencies.initial(PartitionFrequencies.omega(p)));
  }
}
