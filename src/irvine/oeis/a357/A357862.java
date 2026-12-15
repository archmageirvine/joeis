package irvine.oeis.a357;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A357862
 * @author Gregory Morse
 */
public class A357862 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A357862() {
    super(true, p -> ordered(runSums(p), true, true));
  }
}
