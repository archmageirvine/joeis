package irvine.oeis.a164;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000578;

/**
 * A164883 Cubes with the property that the sum of the cubes of the digits is also a cube.
 * @author Gregory Morse
 */
public class A164883 extends FilterSequence {

  /** Construct the sequence. */
  public A164883() {
    super(1, new A000578(), n -> Predicates.CUBE.is(Functions.DIGIT_SUM_CUBES.l(n)));
  }
}
