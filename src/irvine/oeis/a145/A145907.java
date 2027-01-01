package irvine.oeis.a145;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A145907 Primes p such that p + ceiling(sqrt(p)) is also prime.
 * @author Gregory Morse
 */
public class A145907 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A145907() {
    super(1, p -> p.add(Functions.SQRT.z(p)).add(1).isProbablePrime());
  }
}
