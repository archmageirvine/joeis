package irvine.oeis.a357;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A357861
 * @author Gregory Morse
 */
public class A357861 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A357861() {
    super(true, p -> ordered(runSums(p), false, false));
  }
}
