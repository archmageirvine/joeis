package irvine.oeis.a357;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A357863
 * @author Gregory Morse
 */
public class A357863 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A357863() {
    super(false, p -> !ordered(runSums(p), true, true));
  }
}
