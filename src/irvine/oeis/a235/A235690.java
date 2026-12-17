package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterNumberSequence;

/**
 * A235690 Semiprimes which have one or more occurrences of exactly two different digits.
 * @author Gregory Morse
 */
public class A235690 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A235690() {
    super(1, 10, k -> Functions.DISTINCT_DIGIT_COUNT.i(k) == 2 && Predicates.SEMIPRIME.is(k));
  }
}
