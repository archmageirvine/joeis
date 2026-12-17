package irvine.oeis.a370;

import irvine.oeis.HeinzPartitionSequence;
import irvine.oeis.PrimeIndexChoices;

/**
 * A370647 Numbers such that only one set can be obtained by choosing a different prime factor of each prime index.
 * @author Gregory Morse
 */
public class A370647 extends HeinzPartitionSequence {

  /** Construct the sequence. */
  public A370647() {
    super(true, p -> PrimeIndexChoices.uniqueSet(p, true));
  }
}
