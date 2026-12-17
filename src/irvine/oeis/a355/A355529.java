package irvine.oeis.a355;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PrimeIndexChoices;

/**
 * A355529 Numbers of which it is not possible to choose a different prime factor of each prime index (with multiplicity).
 * @author Gregory Morse
 */
public class A355529 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A355529() {
    super(false, p -> PrimeIndexChoices.distinct(p, true).isZero());
  }
}
