package irvine.oeis.a338;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A338906 Semiprimes whose prime indices sum to an even number.
 * @author Gregory Morse
 */
public class A338906 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A338906() {
    super(false, p -> p.length == 2 && (sum(p) & 1) == 0);
  }
}
