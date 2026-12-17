package irvine.oeis.a266;

import java.util.stream.IntStream;

import irvine.math.predicate.Predicates;
import irvine.oeis.FiniteSequence;

/**
 * A266369 Four-digit primes such that simultaneously swapping the first two digits and swapping the last two digits produces another prime.
 * @author Georg Fischer
 */
public class A266369 extends FiniteSequence {

  /** Construct the sequence. */
  public A266369() {
    super(1, FINITE, IntStream.range(1000, 10000).filter(n -> Predicates.PRIME.is(n)
      && Predicates.PRIME.is(1000 * (n / 100 % 10) + 100 * (n / 1000) + 10 * (n % 10) + n / 10 % 10)).toArray());
  }
}
