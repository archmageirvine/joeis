package irvine.oeis.a357;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A357850
 * @author Gregory Morse
 */
public class A357850 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A357850() {
    super(false, p -> !ordered(runSums(p), false, false));
  }
}
