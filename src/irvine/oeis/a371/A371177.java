package irvine.oeis.a371;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A371177 Positive integers whose prime indices include all distinct divisors of all prime indices.
 * @author Gregory Morse
 */
public class A371177 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A371177() {
    super(true, p -> divisorClosed(p));
  }
}
