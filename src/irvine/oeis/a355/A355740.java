package irvine.oeis.a355;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PrimeIndexChoices;

/**
 * A355740 Numbers of which it is not possible to choose a different divisor of each prime index.
 * @author Gregory Morse
 */
public class A355740 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A355740() {
    super(false, p -> PrimeIndexChoices.distinct(p, false).isZero());
  }
}
