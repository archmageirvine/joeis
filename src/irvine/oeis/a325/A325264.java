package irvine.oeis.a325;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PartitionFrequencies;

/**
 * A325264 Numbers whose omega-sequence sums to 7.
 * @author Gregory Morse
 */
public class A325264 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A325264() {
    super(false, p -> sum(PartitionFrequencies.omega(p)) == 7);
  }
}
