package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PartitionFrequencies;

/**
 * A325387 Numbers with adjusted frequency depth 4 whose prime indices cover an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A325387 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325387() {
    super(false, p -> PartitionFrequencies.initial(p) && PartitionFrequencies.omega(p).length == 4);
  }
}
