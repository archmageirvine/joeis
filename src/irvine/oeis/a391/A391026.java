package irvine.oeis.a391;

import irvine.factor.factor.Jaguar;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterNumberSequence;

/**
 * A391026 Even numbers that are neither powerful nor squarefree.
 * @author Gregory Morse
 */
public class A391026 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A391026() {
    super(1, 2, 2, n -> !Predicates.SQUARE_FREE.is(n) && Jaguar.factor(n).minExponent() == 1);
  }
}
