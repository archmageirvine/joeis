package irvine.oeis.a180;

import java.util.stream.IntStream;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FiniteSequence;

/**
 * A180467 Six-digit integers that are concatenation and product of three 2-digit primes.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A180467 extends FiniteSequence {

  /** Construct the sequence. */
  public A180467() {
    super(1, FINITE, IntStream.range(100000, 1000000).filter(n -> n / 100 % 100 >= 10 && n % 100 >= 10
      && Predicates.PRIME.is(n / 10000) && Predicates.PRIME.is(n / 100 % 100) && Predicates.PRIME.is(n % 100)
      && Functions.BIG_OMEGA.i(n) == 3 && Functions.LPF.i(n) >= 10 && Functions.GPF.i(n) < 100).toArray());
  }
}
