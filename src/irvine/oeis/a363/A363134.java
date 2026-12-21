package irvine.oeis.a363;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A363134 Positive integers whose multiset of prime indices satisfies: (length) = 2*(minimum).
 * @author Gregory Morse
 */
public class A363134 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A363134() {
    super(false, p -> p.length == 2L * p[p.length - 1]);
  }
}
