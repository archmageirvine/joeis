package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A116544 Triangular numbers for which the multiplicative digital root is also a triangular number.
 * @author Gregory Morse
 */
public class A116544 extends FilterSequence {

  /** Construct the sequence. */
  public A116544() {
    super(1, new A000217(), n -> Predicates.TRIANGULAR.is(Functions.DIGIT_PRODUCT_ROOT.l(n)));
  }
}
