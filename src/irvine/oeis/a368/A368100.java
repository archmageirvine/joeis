package irvine.oeis.a368;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PrimeIndexChoices;

/**
 * A368100 Numbers of which it is possible to choose a different prime factor of each prime index.
 * @author Gregory Morse
 */
public class A368100 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A368100() {
    super(true, p -> !PrimeIndexChoices.distinct(p, true).isZero());
  }
}
