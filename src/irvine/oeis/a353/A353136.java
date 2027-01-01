package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A353136 Primes whose gaps to both neighbor primes are triangular numbers.
 * @author Gregory Morse
 */
public class A353136 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A353136() {
    super(1, p -> p.isOdd() && Predicates.TRIANGULAR.is(p.subtract(Functions.PREV_PRIME.z(p)))
      && Predicates.TRIANGULAR.is(Functions.NEXT_PRIME.z(p).subtract(p)));
  }
}
