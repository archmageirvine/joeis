package irvine.oeis.a370;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PrimeIndexChoices;

/**
 * A370810 Numbers n such that only one set can be obtained by choosing a different divisor of each prime index of n.
 * @author Gregory Morse
 */
public class A370810 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A370810() {
    super(true, p -> PrimeIndexChoices.uniqueSet(p, false));
  }
}
