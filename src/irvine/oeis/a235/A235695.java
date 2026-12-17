package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterNumberSequence;

/**
 * A235695 Semiprimes which have one or more occurrences of exactly seven different digits.
 * @author Gregory Morse
 */
public class A235695 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A235695() {
    super(1, 1000000, k -> Functions.DISTINCT_DIGIT_COUNT.i(k) == 7 && Predicates.SEMIPRIME.is(k));
  }
}
