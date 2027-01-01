package irvine.oeis.a181;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000045;

/**
 * A181364 Fibonacci numbers whose digits, when squared, sum to a prime.
 * @author Gregory Morse
 */
public class A181364 extends FilterSequence {

  /** Construct the sequence. */
  public A181364() {
    super(1, new A000045(), n -> Predicates.PRIME.is(Functions.DIGIT_SUM_SQUARES.l(n)));
  }
}
