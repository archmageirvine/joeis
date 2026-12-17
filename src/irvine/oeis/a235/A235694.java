package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterNumberSequence;

/**
 * A235694 Semiprimes which have one or more occurrences of exactly six different digits.
 * @author Gregory Morse
 */
public class A235694 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A235694() {
    super(1, 100000, k -> Functions.DISTINCT_DIGIT_COUNT.i(k) == 6 && Predicates.SEMIPRIME.is(k));
  }
}
