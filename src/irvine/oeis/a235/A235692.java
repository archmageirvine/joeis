package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterNumberSequence;

/**
 * A235692 Semiprimes which have one or more occurrences of exactly four different digits.
 * @author Gregory Morse
 */
public class A235692 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A235692() {
    super(1, 1000, k -> Functions.DISTINCT_DIGIT_COUNT.i(k) == 4 && Predicates.SEMIPRIME.is(k));
  }
}
