package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterNumberSequence;

/**
 * A235693 Semiprimes which have one or more occurrences of exactly five different digits.
 * @author Gregory Morse
 */
public class A235693 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A235693() {
    super(1, 10000, k -> Functions.DISTINCT_DIGIT_COUNT.i(k) == 5 && Predicates.SEMIPRIME.is(k));
  }
}
