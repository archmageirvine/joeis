package irvine.oeis.a118;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A118689 Semiprimes for which the product of the digits is also a semiprime.
 * @author Gregory Morse
 */
public class A118689 extends FilterSequence {

  /** Construct the sequence. */
  public A118689() {
    super(1, new A001358(), n -> Predicates.SEMIPRIME.is(Functions.DIGIT_PRODUCT.z(n)));
  }
}
