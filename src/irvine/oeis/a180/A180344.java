package irvine.oeis.a180;

import java.util.stream.IntStream;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FiniteSequence;

/**
 * A180344 Four-digit semiprimes that are concatenation and product of two 2-digit primes.
 * @author Georg Fischer
 */
public class A180344 extends FiniteSequence {

  /** Construct the sequence. */
  public A180344() {
    super(1, FINITE, IntStream.range(1000, 10000).filter(n -> Predicates.PRIME.is(n / 100) && Predicates.PRIME.is(n % 100)
      && Predicates.SEMIPRIME.is(n) && Functions.LPF.i(n) >= 10 && Functions.GPF.i(n) < 100).toArray());
  }
}
