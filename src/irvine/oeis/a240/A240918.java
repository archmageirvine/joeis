package irvine.oeis.a240;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A240918 Primes p such that p +/- product_of_digits(p) are both semiprimes.
 * @author Gregory Morse
 */
public class A240918 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A240918() {
    super(1, p -> Predicates.SEMIPRIME.is(p.add(Functions.DIGIT_PRODUCT.z(p))) && Predicates.SEMIPRIME.is(p.subtract(Functions.DIGIT_PRODUCT.z(p))));
  }
}
