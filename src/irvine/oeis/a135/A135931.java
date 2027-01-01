package irvine.oeis.a135;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A135931 Primes whose integer square root is not a prime.
 * @author Gregory Morse
 */
public class A135931 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A135931() {
    super(1, p -> !Functions.SQRT.z(p).isProbablePrime());
  }
}
