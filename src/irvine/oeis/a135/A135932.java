package irvine.oeis.a135;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A135932 Primes whose integer square root remainder is also prime.
 * @author Gregory Morse
 */
public class A135932 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A135932() {
    super(1, p -> p.subtract(Functions.SQRT.z(p).square()).isProbablePrime());
  }
}
