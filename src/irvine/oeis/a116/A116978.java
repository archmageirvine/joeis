package irvine.oeis.a116;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000578;

/**
 * A116978 Cubes whose multiplicative digital root is also a cube.
 * @author Gregory Morse
 */
public class A116978 extends FilterSequence {

  /** Construct the sequence. */
  public A116978() {
    super(1, new A000578(), n -> Predicates.CUBE.is(Functions.DIGIT_PRODUCT_ROOT.l(n)));
  }
}
