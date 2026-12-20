package irvine.oeis.a275;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a000.A000040;

/**
 * A275338 Smallest prime p where a base b with 1 &lt; b &lt; p exists such that b^(p-1) == 1 (mod p^n).
 * @author Georg Fischer
 */
public class A275338 extends LambdaSequence {

  /** Construct the sequence. */
  public A275338() {
    super(1, n -> {
      final A000040 primes = new A000040();
      while (true) {
        final Z p = primes.next();
        final Z modulus = p.pow(n);
        for (Z b = Z.TWO; b.compareTo(p) < 0; b = b.add(1)) {
          if (b.modPow(p.subtract(1), modulus).isOne()) {
            return p;
          }
        }
      }
    });
  }
}
