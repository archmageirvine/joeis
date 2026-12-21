package irvine.oeis.a357;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A357876 The run-sums of the prime indices of n are not weakly increasing.
 * @author Gregory Morse
 */
public class A357876 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A357876() {
    super(false, p -> !ordered(runSums(p), true, false));
  }
}
