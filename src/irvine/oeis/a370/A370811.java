package irvine.oeis.a370;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PrimeIndexChoices;

/**
 * A370811 Numbers such that more than one set can be obtained by choosing a different divisor of each prime index.
 * @author Gregory Morse
 */
public class A370811 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A370811() {
    super(false, p -> !PrimeIndexChoices.uniqueSet(p, false) && !PrimeIndexChoices.distinct(p, false).isZero());
  }
}
