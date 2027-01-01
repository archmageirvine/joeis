package irvine.oeis.a118;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;

/**
 * A118490 Squares for which both the sum of the digits and the product of the digits is a triangular number.
 * @author Gregory Morse
 */
public class A118490 extends FilterSequence {

  /** Construct the sequence. */
  public A118490() {
    super(1, new A118488(), n -> Predicates.TRIANGULAR.is(Functions.DIGIT_PRODUCT.z(n)));
  }
}
