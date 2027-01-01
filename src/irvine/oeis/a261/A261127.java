package irvine.oeis.a261;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A261127 Triangular numbers t such that (sum of digits of t) + (product of digits of t) is a triangular number.
 * @author Gregory Morse
 */
public class A261127 extends FilterSequence {

  /** Construct the sequence. */
  public A261127() {
    super(1, new A000217(), n -> Predicates.TRIANGULAR.is(Functions.DIGIT_PRODUCT.z(n).add(Functions.DIGIT_SUM.l(n))));
  }
}
