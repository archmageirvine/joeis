package irvine.oeis.a180;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A180440 Primes p such that p+reverse(p) is twice a prime.
 * @author Gregory Morse
 */
public class A180440 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A180440() {
    super(1, p -> p.add(Functions.REVERSE.z(p)).isEven() && p.add(Functions.REVERSE.z(p)).divide2().isProbablePrime());
  }
}
