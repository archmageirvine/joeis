package irvine.oeis.a115;

import java.util.stream.IntStream;

import irvine.math.predicate.Predicates;
import irvine.oeis.FiniteSequence;

/**
 * A115939 Numbers k such that the k-th triangular number contains each of the 10 decimal digits exactly once.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A115939 extends FiniteSequence {

  /** Construct the sequence. */
  public A115939() {
    super(1, FINITE, IntStream.rangeClosed(44721, 141420).filter(n -> Predicates.DISTINCT_DIGITS.is(10, (long) n * (n + 1) / 2)).toArray());
  }
}
