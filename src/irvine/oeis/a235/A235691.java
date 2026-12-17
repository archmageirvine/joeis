package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterNumberSequence;

/**
 * A235691 Semiprimes which have one or more occurrences of exactly three different digits.
 * @author Gregory Morse
 */
public class A235691 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A235691() {
    super(1, 100, k -> Functions.DISTINCT_DIGIT_COUNT.i(k) == 3 && Predicates.SEMIPRIME.is(k));
  }
}
