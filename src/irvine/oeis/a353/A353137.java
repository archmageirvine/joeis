package irvine.oeis.a353;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A353137 Primes whose gaps to both neighbor primes are powers of two.
 * @author Gregory Morse
 */
public class A353137 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A353137() {
    super(1, p -> p.isOdd() && Predicates.POWER_OF_TWO.is(p.subtract(Functions.PREV_PRIME.z(p)))
      && Predicates.POWER_OF_TWO.is(Functions.NEXT_PRIME.z(p).subtract(p)));
  }
}
