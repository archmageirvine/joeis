package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PartitionFrequencies;

/**
 * A325247 Numbers whose omega-sequence is strict (no repeated parts).
 * @author Gregory Morse
 */
public class A325247 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325247() {
    super(true, p -> distinct(PartitionFrequencies.omega(p)));
  }
}
