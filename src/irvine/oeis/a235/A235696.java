package irvine.oeis.a235;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterNumberSequence;

/**
 * A235696 Semiprimes which have one or more occurrences of exactly eight different digits.
 * @author Gregory Morse
 */
public class A235696 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A235696() {
    super(1, 10000000, k -> Functions.DISTINCT_DIGIT_COUNT.i(k) == 8 && Predicates.SEMIPRIME.is(k));
  }
}
