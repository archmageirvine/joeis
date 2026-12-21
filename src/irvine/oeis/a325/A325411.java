package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PartitionFrequencies;

/**
 * A325411 Numbers whose omega-sequence has repeated parts.
 * @author Gregory Morse
 */
public class A325411 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325411() {
    super(false, p -> !distinct(PartitionFrequencies.omega(p)));
  }
}
