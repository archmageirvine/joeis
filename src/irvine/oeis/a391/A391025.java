package irvine.oeis.a391;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterNumberSequence;

/**
 * A391025 Odd numbers that are neither powerful nor squarefree.
 * @author Gregory Morse
 */
public class A391025 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A391025() {
    super(1, 1, 2, n -> !Predicates.SQUARE_FREE.is(n) && Jaguar.factor(n).minExponent() == 1);
  }
}
