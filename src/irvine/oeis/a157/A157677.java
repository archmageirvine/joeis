package irvine.oeis.a157;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A157677 Primes p such that p + (product of digits of p) is also prime.
 * @author Gregory Morse
 */
public class A157677 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A157677() {
    super(1, p -> p.add(Functions.DIGIT_PRODUCT.z(p)).isProbablePrime());
  }
}
