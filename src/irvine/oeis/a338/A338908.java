package irvine.oeis.a338;

import irvine.oeis.PrimeIndexPredicateSequence;

/**
 * A338908 Squarefree semiprimes whose prime indices sum to an even number.
 * @author Gregory Morse
 */
public class A338908 extends PrimeIndexPredicateSequence {

  /** Construct the sequence. */
  public A338908() {
    super(false, p -> p.length == 2 && p[0] != p[1] && (sum(p) & 1) == 0);
  }
}
