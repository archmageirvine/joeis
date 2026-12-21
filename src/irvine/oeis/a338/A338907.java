package irvine.oeis.a338;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A338907 Semiprimes whose prime indices sum to an odd number.
 * @author Gregory Morse
 */
public class A338907 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A338907() {
    super(false, p -> p.length == 2 && (sum(p) & 1) != 0);
  }
}
