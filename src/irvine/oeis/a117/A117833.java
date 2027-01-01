package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A117833 Triangular numbers for which the product of the digits is a cube.
 * @author Gregory Morse
 */
public class A117833 extends FilterSequence {

  /** Construct the sequence. */
  public A117833() {
    super(1, new A000217(), n -> Predicates.CUBE.is(Functions.DIGIT_PRODUCT.z(n)));
  }
}
