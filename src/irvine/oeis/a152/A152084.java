package irvine.oeis.a152;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A152084 Primes p such that p + 2^floor(log_2(p)) is prime.
 * @author Gregory Morse
 */
public class A152084 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A152084() {
    super(1, p -> p.add(Z.ONE.shiftLeft(p.bitLength() - 1)).isProbablePrime());
  }
}
