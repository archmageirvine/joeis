package irvine.oeis.a094;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A094890 Triangular numbers whose sum of squared digits is also triangular.
 * @author Gregory Morse
 */
public class A094890 extends FilterSequence {

  /** Construct the sequence. */
  public A094890() {
    super(1, new A000217(), n -> Predicates.TRIANGULAR.is(Functions.DIGIT_SUM_SQUARES.l(n)));
  }
}
