package irvine.oeis.a154;

import java.util.stream.IntStream;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FiniteSequence;

/**
 * A154579 Primes p = prime(k) such that all the digits of the concatenation of p and k are distinct.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A154579 extends FiniteSequence {

  /** Construct the sequence. */
  public A154579() {
    // From k = 10000 on, the concatenation has at least eleven digits.
    super(1, FINITE, IntStream.range(1, 10000).filter(k -> Predicates.DISTINCT_DIGITS.is(10, Long.parseLong(String.valueOf(Functions.PRIME.i(k)) + k)))
      .map(Functions.PRIME::i).toArray());
  }
}
