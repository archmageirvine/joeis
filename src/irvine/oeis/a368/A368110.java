package irvine.oeis.a368;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PrimeIndexChoices;

/**
 * A368110 Numbers of which it is possible to choose a different divisor of each prime index.
 * @author Gregory Morse
 */
public class A368110 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A368110() {
    super(true, p -> !PrimeIndexChoices.distinct(p, false).isZero());
  }
}
