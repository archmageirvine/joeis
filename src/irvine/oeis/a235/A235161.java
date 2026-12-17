package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterNumberSequence;

/**
 * A235161 Primes which have one or more occurrences of exactly nine different digits.
 * @author Gregory Morse
 */
public class A235161 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A235161() {
    super(1, 100000000, k -> Functions.DISTINCT_DIGIT_COUNT.i(k) == 9 && Predicates.PRIME.is(k));
  }
}
