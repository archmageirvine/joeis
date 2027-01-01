package irvine.oeis.a345;

import irvine.math.z.Z;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A345239 Primes p such that p+2^k is composite for all k with 2^k &lt; p.
 * @author Gregory Morse
 */
public class A345239 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A345239() {
    super(1, p -> {
      for (int k = 1; k < p.bitLength(); ++k) {
        if (p.add(Z.ONE.shiftLeft(k)).isProbablePrime()) {
          return false;
        }
      }
      return p.isOdd();
    });
  }
}
