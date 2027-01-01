package irvine.oeis.a145;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A145908 Primes p such that p + floor(sqrt(p)) OR p + ceiling(sqrt(p)) is also prime.
 * @author Gregory Morse
 */
public class A145908 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A145908() {
    super(1, p -> p.add(Functions.SQRT.z(p)).isProbablePrime() || p.add(Functions.SQRT.z(p)).add(1).isProbablePrime());
  }
}
