package irvine.oeis.a355;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PrimeIndexChoices;

/**
 * A355535 Odd numbers of which it is not possible to choose a different prime factor of each prime index.
 * @author Gregory Morse
 */
public class A355535 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A355535() {
    super(false, p -> p[p.length - 1] > 1 && PrimeIndexChoices.distinct(p, true).isZero());
  }
}
