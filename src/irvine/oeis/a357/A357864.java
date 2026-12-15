package irvine.oeis.a357;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A357864
 * @author Gregory Morse
 */
public class A357864 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A357864() {
    super(true, p -> ordered(runSums(p), false, true));
  }
}
