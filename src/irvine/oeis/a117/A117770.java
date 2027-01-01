package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000045;

/**
 * A117770 Fibonacci numbers for which the product of the digits is also a Fibonacci number.
 * @author Gregory Morse
 */
public class A117770 extends FilterSequence {

  /** Construct the sequence. */
  public A117770() {
    super(1, new A000045(), (k, n) -> k != 2 && Predicates.FIBONACCI.is(Functions.DIGIT_PRODUCT.z(n)));
  }
}
