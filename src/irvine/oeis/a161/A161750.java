package irvine.oeis.a161;

import java.util.stream.IntStream;

import irvine.math.predicate.Predicates;
import irvine.oeis.FiniteSequence;

/**
 * A161750 Numbers n such that the decimal digits of 123456789*n are all distinct.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A161750 extends FiniteSequence {

  /** Construct the sequence. */
  public A161750() {
    super(1, FINITE, IntStream.rangeClosed(0, (int) (9876543210L / 123456789))
      .filter(n -> Predicates.DISTINCT_DIGITS.is(10, n * 123456789L)).toArray());
  }
}
