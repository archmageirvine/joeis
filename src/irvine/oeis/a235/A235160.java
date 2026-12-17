package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterNumberSequence;

/**
 * A235160 Primes which have one or more occurrences of exactly eight different digits.
 * @author Gregory Morse
 */
public class A235160 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A235160() {
    super(1, 10000000, k -> Functions.DISTINCT_DIGIT_COUNT.i(k) == 8 && Predicates.PRIME.is(k));
  }
}
