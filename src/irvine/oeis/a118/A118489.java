package irvine.oeis.a118;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000290;

/**
 * A118489 Squares for which the product of the digits is a triangular number.
 * @author Gregory Morse
 */
public class A118489 extends FilterSequence {

  /** Construct the sequence. */
  public A118489() {
    super(1, new A000290(), n -> Predicates.TRIANGULAR.is(Functions.DIGIT_PRODUCT.z(n)));
  }
}
