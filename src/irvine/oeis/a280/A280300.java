package irvine.oeis.a280;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A280300 Primes such that the Wilson quotient and the Fermat quotient satisfy 2*((p-1)!+1)/p +(2^(p-1)-1)/p == 0 (mod p).
 * @author Georg Fischer
 */
public class A280300 extends FilterSequence {

  /** Construct the sequence. */
  public A280300() {
    super(1, new A000040(), p -> {
      final Z m = p.square();
      Z f = Z.ONE;
      for (Z k = Z.TWO; k.compareTo(p) < 0; k = k.add(1)) {
        f = f.modMultiply(k, m);
      }
      return f.multiply2().add(1).add(Z.TWO.modPow(p.subtract(1), m)).mod(m).isZero();
    });
  }
}
