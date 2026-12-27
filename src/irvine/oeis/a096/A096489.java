package irvine.oeis.a096;

import java.util.stream.IntStream;

import irvine.math.predicate.Predicates;
import irvine.oeis.FiniteSequence;

/**
 * A096489 Noncomposite numbers n such that number of decimal digits of n = number of divisors of n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A096489 extends FiniteSequence {

  /** Construct the sequence. */
  public A096489() {
    // The only noncomposites are 1 (one divisor) and primes (two).
    super(1, FINITE, IntStream.concat(IntStream.of(1), IntStream.range(10, 100).filter(Predicates.PRIME::is)).toArray());
  }
}
