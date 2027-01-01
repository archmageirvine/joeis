package irvine.oeis.a118;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A118690 Semiprimes for which both the sum and the product of the digits is also a semiprime.
 * @author Gregory Morse
 */
public class A118690 extends FilterSequence {

  /** Construct the sequence. */
  public A118690() {
    super(1, new A001358(), n -> Predicates.SEMIPRIME.is(Functions.DIGIT_SUM.l(n)) && Predicates.SEMIPRIME.is(Functions.DIGIT_PRODUCT.z(n)));
  }
}
